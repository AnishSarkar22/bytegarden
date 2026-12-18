#!/usr/bin/env node
/**
 * Keeps the example outputs shown on the site real: compiles and runs the Java examples with
 * a real JDK and saves what they print.
 *
 *   pnpm examples          run every example whose output a note shows, and (re)write X.out
 *   pnpm examples:check    change nothing: compile every example, and fail if any X.out is out
 *                          of date or any .java file isn't shown by a note
 *
 * A note shows an example's output with `<include lang="text" ...>./X.out</include>`, which is
 * how this script knows which examples to run. Next to `X.java`:
 *   X.in    what the program reads from System.in (also shown on the site as the Input tab)
 *   X.args  its command-line arguments, space-separated ("double quotes" group words)
 * A file with a `package` line is compiled together with every file under its package root (the
 * folder its package path starts from, so packages can import each other) and run by its full
 * name, e.g. `bookdetails.Main` or `bank.Main`.
 *
 * Spring: a file that imports `org.springframework` is compiled and run with the Spring jars on the
 * classpath. The jars are listed in scripts/spring/pom.xml and fetched once with Maven into
 * node_modules/.cache/spring-jars (so Maven is only needed for Spring examples). Spring's own
 * logging is switched off (scripts/spring/logging.properties), so its output stays the same on
 * every run. Examples register their classes directly (`new AnnotationConfigApplicationContext(A.class)`),
 * so they can stay in the default package, like the other examples.
 */
import { spawnSync } from 'node:child_process';
import { existsSync, mkdirSync, mkdtempSync, openSync, closeSync, readFileSync, readdirSync, rmSync, statSync, writeFileSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { basename, delimiter, dirname, join, relative, resolve } from 'node:path';

const ROOT = resolve(import.meta.dirname, '..');
const CONTENT = join(ROOT, 'content');
const SPRING_DIR = join(ROOT, 'scripts', 'spring');
const SPRING_JARS = join(ROOT, 'node_modules', '.cache', 'spring-jars');
const JAVA_RELEASE = '21';
const TIMEOUT_MS = 20_000;
const check = process.argv.includes('--check');

type Compiled = { out: string; pkg: string | undefined; ok: boolean; errors: string; spring: boolean };
type RunResult = { output: string } | { error: string };

const walk = (dir: string, ext: string): string[] =>
  readdirSync(dir).flatMap((f) => {
    const p = join(dir, f);
    return statSync(p).isDirectory() ? walk(p, ext) : p.endsWith(ext) ? [p] : [];
  });
const rel = (p: string): string => relative(ROOT, p);
const pkgOf = (src: string): string | undefined => src.match(/^\s*package\s+([\w.]+)\s*;/m)?.[1];

/** the folder a package's path starts from: `x/bank/loans` for `bank.loans` gives `x` (or the file's own folder if they don't match) */
function packageRoot(javaFile: string, pkg: string): string {
  let dir = dirname(javaFile);
  for (const segment of pkg.split('.').reverse()) {
    if (basename(dir) !== segment) return dirname(javaFile);
    dir = dirname(dir);
  }
  return dir;
}

const usesSpring = (src: string): boolean => /\bimport\s+(static\s+)?org\.springframework\./.test(src);

/** the Spring jars as a classpath, fetched with Maven the first time a Spring example needs them */
let springClasspath: string | undefined;
function springJars(): string {
  if (springClasspath) return springClasspath;
  const jars = (): string[] => (existsSync(SPRING_JARS) ? readdirSync(SPRING_JARS).filter((f) => f.endsWith('.jar')) : []);
  if (jars().length === 0) {
    console.log('Fetching the Spring jars (once, with Maven)...');
    mkdirSync(SPRING_JARS, { recursive: true });
    const r = spawnSync('mvn', ['-q', '-B', '-f', join(SPRING_DIR, 'pom.xml'), 'dependency:copy-dependencies', `-DoutputDirectory=${SPRING_JARS}`], { encoding: 'utf8', shell: process.platform === 'win32' });
    if (r.error || r.status !== 0) {
      throw new Error(`Couldn't fetch the Spring jars (is Maven installed?):\n${r.error?.message ?? r.stdout + r.stderr}`);
    }
  }
  springClasspath = jars().map((f) => join(SPRING_JARS, f)).join(delimiter);
  return springClasspath;
}

/** compile a file (or, for a package, every file under its package root, so packages can import each other) into a fresh temp dir */
function compile(javaFile: string): Compiled {
  const out = mkdtempSync(join(tmpdir(), 'examples-'));
  const pkg = pkgOf(readFileSync(javaFile, 'utf8'));
  const sources = pkg ? walk(packageRoot(javaFile, pkg), '.java') : [javaFile];
  const spring = sources.some((s) => usesSpring(readFileSync(s, 'utf8')));
  const args = ['--release', JAVA_RELEASE, '-d', out];
  if (spring) args.push('-cp', springJars());
  const r = spawnSync('javac', [...args, ...sources], { encoding: 'utf8' });
  if (r.error) throw new Error(`Couldn't run javac (is a JDK installed?): ${r.error.message}`);
  return { out, pkg, ok: r.status === 0, errors: r.stderr, spring };
}

/** run a compiled example with its .in/.args; stdout and stderr interleaved, like a terminal */
function run(javaFile: string): RunResult {
  const { out, pkg, ok, errors, spring } = compile(javaFile);
  try {
    if (!ok) return { error: `doesn't compile:\n${errors}` };
    const base = javaFile.slice(0, -'.java'.length);
    const stdin: Buffer | string = existsSync(base + '.in') ? readFileSync(base + '.in') : '';
    const args = existsSync(base + '.args')
      ? [...readFileSync(base + '.args', 'utf8').matchAll(/"([^"]*)"|(\S+)/g)].map((m) => m[1] ?? m[2] ?? '')
      : [];
    const className = (pkg ? pkg + '.' : '') + basename(base);
    const log = join(out, 'output.txt');
    const fd = openSync(log, 'w');
    const jvmArgs = ['-Dstdout.encoding=UTF-8', '-Dstderr.encoding=UTF-8'];
    if (spring) jvmArgs.push(`-Djava.util.logging.config.file=${join(SPRING_DIR, 'logging.properties')}`);
    const classpath = spring ? [out, springJars()].join(delimiter) : out;
    const r = spawnSync('java', [...jvmArgs, '-cp', classpath, className, ...args], { input: stdin, stdio: ['pipe', fd, fd], timeout: TIMEOUT_MS });
    closeSync(fd);
    if ((r.error as NodeJS.ErrnoException | undefined)?.code === 'ETIMEDOUT') return { error: `didn't finish in ${TIMEOUT_MS / 1000}s (waiting for input without a .in file, or never ends)` };
    // LF line endings (Java prints CRLF on Windows) and one trailing newline, so the file and the code block end cleanly
    return { output: readFileSync(log, 'utf8').replace(/\r\n/g, '\n').replace(/\s+$/, '') + '\n' };
  } finally {
    rmSync(out, { recursive: true, force: true });
  }
}

// which outputs the notes show, and which files they include at all
const shownOutputs = new Set<string>();
const included = new Set<string>();
for (const mdx of walk(CONTENT, '.mdx')) {
  for (const m of readFileSync(mdx, 'utf8').matchAll(/<include[^>]*>([^<]+)<\/include>/g)) {
    const target = resolve(dirname(mdx), m[1].trim());
    included.add(target);
    if (target.endsWith('.out')) shownOutputs.add(target);
  }
}

let problems = 0;
const fail = (msg: string): void => {
  problems++;
  console.log(`✗ ${msg}`);
};

for (const outFile of [...shownOutputs].sort()) {
  const javaFile = outFile.replace(/\.out$/, '.java');
  if (!existsSync(javaFile)) {
    fail(`${rel(outFile)}: no ${basename(javaFile)} next to it`);
    continue;
  }
  const r = run(javaFile);
  if ('error' in r) {
    fail(`${rel(javaFile)} ${r.error}`);
    continue;
  }
  const current = existsSync(outFile) ? readFileSync(outFile, 'utf8') : null;
  if (current === r.output) {
    console.log(`✓ ${rel(outFile)}`);
  } else if (check) {
    fail(`${rel(outFile)} is out of date (run pnpm examples)`);
  } else {
    writeFileSync(outFile, r.output);
    console.log(`${current === null ? '+' : '↻'} ${rel(outFile)}`);
  }
}

if (check) {
  // every example must compile and be shown somewhere, even when its output isn't
  for (const javaFile of walk(CONTENT, '.java')) {
    if (!included.has(javaFile)) fail(`${rel(javaFile)} isn't shown by any note`);
    if (shownOutputs.has(javaFile.replace(/\.java$/, '.out'))) continue; // already compiled above
    const { out, ok, errors } = compile(javaFile);
    rmSync(out, { recursive: true, force: true });
    if (!ok) fail(`${rel(javaFile)} doesn't compile:\n${errors}`);
  }
}

console.log(problems ? `\n${problems} problem(s)` : '\nAll examples OK');
process.exit(problems ? 1 : 0);
