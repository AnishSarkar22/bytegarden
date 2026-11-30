/**
 * Compiles and runs Java in the reader's browser with CheerpJ (https://cheerpj.com).
 *
 * - CheerpJ loads lazily, on the first Run, from its CDN (required by its free licence).
 * - Java 21's own javac does the compiling, so there is no extra compiler download.
 * - CheerpJ allows one runtime per page and writes all program output into the element with
 *   id="console" (rendered in Layout.astro), so runs from every playground go through one queue.
 */
import RUNNER from './BytegardenRunner.java?raw';

declare global {
  function cheerpjInit(options?: { version?: number; status?: 'splash' | 'none' | 'default' }): Promise<void>;
  function cheerpjRunMain(className: string, classPath: string, ...args: string[]): Promise<number>;
  function cheerpOSAddStringFile(path: string, data: string | Uint8Array): void;
}

const LOADER = 'https://cjrtnc.leaningtech.com/5.0/loader.js';
const JAVA_VERSION = 21;

export type Phase = 'waiting' | 'starting' | 'compiling' | 'running';

export interface RunResult {
  /** which step produced the exit code */
  step: 'compile' | 'run';
  exitCode: number;
  output: string;
}

const INTERNAL_FRAME = /^\s*at (?:java\.lang\.invoke\.|jdk\.internal\.reflect\.|java\.lang\.reflect\.Method\.|BytegardenRunner\.)/;

let ready: Promise<void> | null = null;
let queue: Promise<unknown> = Promise.resolve();
let busy = false;
let runs = 0;

function loadRuntime(): Promise<void> {
  ready ??= (async () => {
    if (typeof cheerpjInit !== 'function') {
      await new Promise<void>((resolve, reject) => {
        const script = document.createElement('script');
        script.src = LOADER;
        script.onload = () => resolve();
        script.onerror = () => reject(new Error('Could not download the Java runtime. Check your connection and try again.'));
        document.head.append(script);
      });
    }
    await cheerpjInit({ version: JAVA_VERSION, status: 'none' });
  })();
  ready.catch(() => (ready = null)); // allow a retry after a failed download
  return ready;
}

/** One source file of a program. */
export interface SourceFile {
  /** what the reader sees, e.g. `bookdetails/Book.java` */
  name: string;
  source: string;
}

/**
 * Run one program, made of one or more source files. Calls are queued, because CheerpJ can only
 * run one program at a time.
 */
export function runJava(
  files: SourceFile[],
  stdin: string,
  args: string[],
  onPhase: (phase: Phase) => void,
  onOutput: (text: string) => void,
): Promise<RunResult> {
  if (busy) onPhase('waiting');
  const job = queue.then(async () => {
    busy = true;
    try {
      return await run(files, stdin, args, onPhase, onOutput);
    } finally {
      busy = false;
    }
  });
  queue = job.catch(() => {});
  return job;
}

async function run(
  files: SourceFile[],
  stdin: string,
  args: string[],
  onPhase: (phase: Phase) => void,
  onOutput: (text: string) => void,
): Promise<RunResult> {
  const mainClass = findMainClass(files);
  // javac is given each file directly, so folders don't matter to it: every file is written
  // flat under /str/, named after its public type as javac requires.
  const paths = files.map((f) => `/str/${fileNameOf(f.source)}`);
  if (new Set(paths).size !== paths.length) throw new Error('Two files declare the same public class.');

  if (!ready) onPhase('starting');
  await loadRuntime();

  const sink = document.getElementById('console');
  if (!sink) throw new Error('Missing the #console element CheerpJ writes output to.');
  // javac prints the /str/ paths it was given (readers only need the file name), and stack
  // traces a program prints itself include the frames of the launcher that called its main.
  const read = () =>
    sink.innerText
      .replaceAll('/str/', '')
      .split('\n')
      .filter((line) => !INTERNAL_FRAME.test(line))
      .join('\n');
  const observer = new MutationObserver(() => onOutput(read()));
  observer.observe(sink, { childList: true, subtree: true, characterData: true });

  try {
    // Fresh output folder per run, so classes from an earlier run can't leak in.
    const out = `/files/bytegarden/${Date.now()}-${++runs}/`;
    cheerpOSAddStringFile('/str/BytegardenRunner.java', RUNNER);
    files.forEach((f, i) => cheerpOSAddStringFile(paths[i], f.source));
    cheerpOSAddStringFile('/str/stdin.txt', stdin);

    sink.textContent = '';
    onPhase('compiling');
    const compiled = await cheerpjRunMain(
      'com.sun.tools.javac.Main', out, ...paths, '/str/BytegardenRunner.java', '-d', out,
    );
    if (compiled !== 0) return { step: 'compile', exitCode: compiled, output: read() };

    sink.textContent = '';
    onOutput('');
    onPhase('running');
    const exitCode = await cheerpjRunMain('BytegardenRunner', out, '/str/stdin.txt', mainClass, ...args);
    return { step: 'run', exitCode, output: read() };
  } finally {
    observer.disconnect();
  }
}

/** The class whose main method to run: the first file, in tab order, that has one. */
function findMainClass(files: SourceFile[]): string {
  for (const f of files) {
    const main = analyze(f.source).mainClass;
    if (main) return main;
  }
  throw new Error('No `public static void main(String[] args)` method found.');
}

/** The file name javac needs for this source: its public top-level type, or failing that its first type. */
export function fileNameOf(source: string): string {
  return analyze(source).fileName;
}

/**
 * Find the file name javac needs (the public top-level type) and the class whose main method
 * to run (as a binary name, e.g. `pkg.Outer$Inner`), or null when there is no main. Comments and
 * string literals are blanked first, so a commented-out main or a brace inside a string can't
 * mislead it.
 */
export function analyze(source: string): { fileName: string; mainClass: string | null } {
  const code = source.replace(
    /"""[\s\S]*?"""|"(?:\\.|[^"\\\n])*"|'(?:\\.|[^'\\\n])*'|\/\*[\s\S]*?\*\/|\/\/[^\n]*/g,
    (m) => m.replace(/[^\n]/g, ' '),
  );
  const pkg = code.match(/^\s*package\s+([\w.]+)\s*;/m)?.[1];
  const publicType = code.match(
    /\bpublic\s+(?:(?:abstract|final|sealed|non-sealed|strictfp|static)\s+)*(?:class|interface|enum|record)\s+(\w+)/,
  )?.[1];
  const firstType = code.match(/\b(?:class|interface|enum|record)\s+(\w+)/)?.[1];

  // Walk declarations and braces to see which (possibly nested) type encloses main.
  const stack: (string | null)[] = [];
  let pending: string | null = null;
  let main: string | null = null;
  for (const m of code.matchAll(/\b(?:class|interface|enum|record)\s+(\w+)|[{}]|\bstatic\s+void\s+main\s*\(/g)) {
    const t = m[0];
    if (t === '{') {
      stack.push(pending);
      pending = null;
    } else if (t === '}') {
      stack.pop();
    } else if (m[1]) {
      pending = m[1];
    } else if (!main) {
      main = stack.filter(Boolean).join('$') || null;
    }
  }
  const fileName = `${publicType ?? main?.split('$')[0] ?? firstType ?? 'Main'}.java`;
  return { fileName, mainClass: main && (pkg ? `${pkg}.${main}` : main) };
}
