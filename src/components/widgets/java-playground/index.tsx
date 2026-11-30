import { useMemo, useRef, useState } from 'react';
import { HugeiconsIcon, type IconSvgElement } from '@hugeicons/react';
import { ArrowTurnBackwardIcon, Copy01Icon, KeyboardIcon, Loading03Icon, PlayIcon, Tick02Icon } from '@hugeicons/core-free-icons';
import { JavaEditor } from './editor';
import { analyze, runJava, type Phase, type RunResult } from './runtime';

type Status =
  | { kind: 'idle' }
  | { kind: 'busy'; phase: Phase; since: number }
  | { kind: 'done'; result: RunResult; ms: number }
  | { kind: 'error'; message: string };

const PHASE_TEXT: Record<Phase, string> = {
  waiting: 'Waiting for another program on this page to finish…',
  starting: 'Starting Java in your browser… (the first run downloads the runtime)',
  compiling: 'Compiling…',
  running: 'Running…',
};

/**
 * An editable Java example that compiles and runs in the browser.
 *
 * In MDX:
 *   import swap from './Swap.java?raw';
 *   <JavaPlayground code={swap} />
 *
 * - `stdin` pre-fills the Input box (shown automatically when the code reads System.in).
 * - `args` pre-fills the Arguments field, passed to main as `String[] args` (space-separated,
 *   "double quotes" group words).
 * - `runnable={false}` shows the code without a Run button, for programs that can't run in a
 *   browser (they never end, freeze the tab, or behave differently from a real JVM). `note` says
 *   why, and readers are told to run it with `java File.java` on their computer.
 *
 * A program split over several files takes `files` instead of `code`, shown as tabs and compiled
 * together. The keys are the names on the tabs; the first file (in tab order) with a main method
 * is the one that runs:
 *   import book from './bookdetails/Book.java?raw';
 *   import main from './bookdetails/Main.java?raw';
 *   <JavaPlayground files={{ 'bookdetails/Main.java': main, 'bookdetails/Book.java': book }} />
 */
export function JavaPlayground({
  code,
  files,
  stdin = '',
  args,
  runnable = true,
  note,
}: {
  code?: string;
  files?: Record<string, string>;
  stdin?: string;
  args?: string;
  runnable?: boolean;
  note?: string;
}) {
  // A single `code` file gets its name from the code itself (see fileName below).
  const [originals] = useState(() =>
    Object.entries(files ?? { '': code ?? '' }).map(([name, text]) => ({ name, source: text.replace(/\s+$/, '') })),
  );
  const multi = originals.length > 1;
  const [sources, setSources] = useState(() => originals.map((f) => f.source));
  const [active, setActive] = useState(0);
  const [input, setInput] = useState(stdin);
  const [argText, setArgText] = useState(args ?? '');
  const [copied, setCopied] = useState(false);
  const [showInput, setShowInput] = useState(stdin !== '' || originals.some((f) => /System\.in\b/.test(f.source)));
  const [output, setOutput] = useState('');
  const [status, setStatus] = useState<Status>({ kind: 'idle' });
  const [editorKey, setEditorKey] = useState(0);
  const busy = status.kind === 'busy';
  const busyRef = useRef(false);

  // A single file's name follows its code as it's edited (the public class decides it), falling
  // back to the last name that could be worked out.
  const lastName = useRef('Main.java');
  const fileName = useMemo(() => {
    if (multi) return originals[active].name;
    try {
      lastName.current = analyze(sources[0]).fileName;
    } catch {}
    return lastName.current;
  }, [multi, originals, active, sources]);
  const names = multi ? originals.map((f) => f.name) : [fileName];
  // A file without main (one that only shows some methods) can't be run on its own anywhere
  const hasMain = useMemo(() => {
    try {
      return sources.some((src) => analyze(src).mainClass !== null);
    } catch {
      return true;
    }
  }, [sources]);

  async function run() {
    if (busyRef.current) return;
    busyRef.current = true;
    const started = performance.now();
    setOutput('');
    setStatus({ kind: 'busy', phase: 'compiling', since: started });
    try {
      const result = await runJava(
        names.map((name, i) => ({ name, source: sources[i] })),
        input,
        splitArgs(argText),
        (phase) => setStatus({ kind: 'busy', phase, since: performance.now() }),
        setOutput,
      );
      setOutput(result.output);
      setStatus({ kind: 'done', result, ms: performance.now() - started });
    } catch (e) {
      setStatus({ kind: 'error', message: e instanceof Error ? e.message : String(e) });
    } finally {
      busyRef.current = false;
    }
  }

  function reset() {
    setSources(originals.map((f) => f.source));
    setInput(stdin);
    setArgText(args ?? '');
    setEditorKey((k) => k + 1);
  }

  async function copy() {
    await navigator.clipboard.writeText(sources[active]);
    setCopied(true);
    setTimeout(() => setCopied(false), 1500);
  }

  const editedFiles = sources.map((src, i) => src !== originals[i].source);
  const edited = editedFiles.some(Boolean);
  const failed = status.kind === 'error' || (status.kind === 'done' && status.result.exitCode !== 0);

  return (
    // `@container`: the layout follows the playground's own width, not the screen's, so it also
    // fits when indented inside a list. The `@md:` / `@max-md:` classes below switch at 28rem.
    <div className="not-prose @container my-6 overflow-hidden rounded-xl border border-fd-border bg-fd-card text-fd-card-foreground">
      {/* When narrow, the buttons show icons only, Reset appears only once something is edited, and
          a long file name or the file tabs get a row of their own */}
      <div className="flex flex-wrap items-center gap-2 border-b border-fd-border px-3 py-2">
        {multi ? (
          // a row of its own on phones, so every tab is visible and not squeezed beside the buttons
          <div role="tablist" aria-label="Files" className="-my-1 flex min-w-0 flex-1 gap-1 overflow-x-auto py-1 @max-md:basis-full">
            {originals.map((f, i) => {
              const slash = f.name.lastIndexOf('/') + 1;
              return (
                <button
                  key={f.name}
                  type="button"
                  role="tab"
                  aria-selected={i === active}
                  title={f.name}
                  onClick={() => setActive(i)}
                  className={`shrink-0 whitespace-nowrap rounded-md px-2.5 py-1 font-mono text-sm transition-colors ${
                    i === active ? 'bg-fd-accent text-fd-foreground' : 'text-fd-muted-foreground hover:text-fd-foreground'
                  }`}
                >
                  {/* the folder part is left out when narrow, to save room */}
                  <span className="@max-md:hidden">{f.name.slice(0, slash)}</span>
                  {f.name.slice(slash)}
                  {editedFiles[i] && <span aria-label="(edited)"> •</span>}
                </button>
              );
            })}
          </div>
        ) : (
          <div className="flex min-w-0 items-baseline gap-2">
            <span className="truncate font-mono text-sm text-fd-muted-foreground">{fileName}</span>
            {edited && <span className="shrink-0 text-xs text-fd-muted-foreground">(edited)</span>}
          </div>
        )}
        <div className="ms-auto flex shrink-0 items-center gap-1 @md:gap-1.5">
          {runnable && (
            <ToolbarButton
              onClick={() => setShowInput((v) => !v)}
              pressed={showInput}
              icon={KeyboardIcon}
              label="Input"
            />
          )}
          <ToolbarButton
            onClick={reset}
            disabled={!edited || busy}
            icon={ArrowTurnBackwardIcon}
            label="Reset"
            className={edited ? '' : '@max-md:hidden'}
          />
          {runnable && (
          <button
            type="button"
            onClick={run}
            disabled={busy}
            title="Run (Ctrl/⌘ + Enter)"
            className="inline-flex h-9 items-center gap-1.5 rounded-md bg-fd-primary px-3.5 text-sm font-medium text-fd-primary-foreground transition-opacity hover:opacity-90 disabled:opacity-60 @md:h-auto @md:px-3 @md:py-1"
          >
            <HugeiconsIcon
              icon={busy ? Loading03Icon : PlayIcon}
              className={`size-4 ${busy ? 'animate-spin' : ''}`}
              strokeWidth={2}
              aria-hidden="true"
            />
            {busy ? 'Running' : 'Run'}
          </button>
          )}
        </div>
      </div>

      {/* Every file's editor stays mounted (only the active one is shown), so each keeps its own undo history */}
      {originals.map((f, i) => (
        <div key={`${editorKey}-${i}`} className="relative bg-fd-card" hidden={i !== active} role={multi ? 'tabpanel' : undefined}>
          <JavaEditor
            initial={f.source}
            onChange={(src) => setSources((all) => all.map((old, j) => (j === i ? src : old)))}
            onRun={runnable ? run : () => {}}
            label={`Java code: ${names[i]}`}
          />
          {/* Floats over the code's top-right corner. It sits outside the editor's scrolling box,
              so it stays put while the code scrolls. */}
          <button
            type="button"
            onClick={copy}
            title={copied ? 'Copied' : 'Copy code'}
            aria-label={copied ? 'Copied' : 'Copy code'}
            className="absolute inset-e-2 top-2 z-10 inline-flex size-8 items-center justify-center rounded-md border border-fd-border bg-fd-card/80 text-fd-muted-foreground backdrop-blur-sm transition-colors hover:bg-fd-accent hover:text-fd-foreground"
          >
            <HugeiconsIcon icon={copied ? Tick02Icon : Copy01Icon} className="size-4" aria-hidden="true" />
          </button>
        </div>
      ))}

      {runnable && args !== undefined && (
        <label className="flex items-center gap-2 border-t border-fd-border px-3 py-2">
          <span className="shrink-0 text-xs text-fd-muted-foreground">Arguments</span>
          <input
            value={argText}
            onChange={(e) => setArgText(e.target.value)}
            spellCheck={false}
            className="w-full min-w-0 rounded-md border border-fd-border bg-fd-background px-2 py-1 font-mono text-base sm:text-[13px]"
          />
        </label>
      )}

      {!runnable && (
        <p className="m-0 border-t border-fd-border px-3 py-2 text-xs text-fd-muted-foreground">
          {note ? `${note} ` : ''}
          {!hasMain ? null : multi ? (
            <>Run it on your computer: compile all the files together with <code className="font-mono">javac</code>, then run the class with <code className="font-mono">main</code>.</>
          ) : (
            <>Run it on your computer with <code className="font-mono">java {fileName}</code>.</>
          )}
        </p>
      )}

      {runnable && showInput && (
        <label className="block border-t border-fd-border px-3 py-2">
          <span className="mb-1 block text-xs text-fd-muted-foreground">
            Input (what the program reads from System.in, one value per line)
          </span>
          <textarea
            value={input}
            onChange={(e) => setInput(e.target.value)}
            rows={3}
            spellCheck={false}
            className="w-full resize-y rounded-md border border-fd-border bg-fd-background px-2 py-1.5 font-mono text-base sm:text-[13px]"
          />
        </label>
      )}

      {status.kind !== 'idle' && (
        <div className="border-t border-fd-border" aria-live="polite">
          <div
            className={`flex items-center gap-2 px-3 pt-2 text-xs ${failed ? 'text-red-600 dark:text-red-400' : 'text-fd-muted-foreground'}`}
          >
            {busy && <span className="size-2 animate-pulse rounded-full bg-fd-primary" aria-hidden="true" />}
            <StatusText status={status} />
          </div>
          {(output || status.kind === 'done') && (
            <pre className="m-0 max-h-80 overflow-auto whitespace-pre-wrap wrap-break-word bg-transparent px-3 pb-3 pt-1.5 font-mono text-[13px] leading-[1.6]">
              {output || <span className="text-fd-muted-foreground">(no output)</span>}
            </pre>
          )}
        </div>
      )}

      <div className="flex flex-wrap items-center justify-between gap-x-3 gap-y-1 border-t border-fd-border px-3 py-1.5 text-[11px] text-fd-muted-foreground">
        {runnable ? (
          <>
            <span>
              Runs in your browser with Java 21.
              {/* left out when narrow, which is usually a phone with no keyboard */}
              <span className="@max-md:hidden"> Ctrl/⌘ + Enter to run.</span>
            </span>
            <a href="https://cheerpj.com" target="_blank" rel="noreferrer" className="hover:text-fd-foreground">
              Built with CheerpJ
            </a>
          </>
        ) : (
          <span>Java 21</span>
        )}
      </div>
    </div>
  );
}

function StatusText({ status }: { status: Status }) {
  if (status.kind === 'busy') return <span>{PHASE_TEXT[status.phase]}</span>;
  if (status.kind === 'error') return <span>{status.message}</span>;
  if (status.kind === 'done') {
    const { step, exitCode } = status.result;
    const secs = (status.ms / 1000).toFixed(1);
    if (step === 'compile') return <span>Compilation failed · {secs}s</span>;
    return (
      <span>
        {exitCode === 0 ? 'Finished' : `Exited with code ${exitCode}`} · {secs}s
      </span>
    );
  }
  return null;
}

/** A text button in a wide playground; a 32px icon button in a narrow one, where labels don't fit. */
function ToolbarButton({
  onClick,
  disabled,
  pressed,
  icon,
  label,
  className = '',
}: {
  onClick: () => void;
  disabled?: boolean;
  pressed?: boolean;
  icon: IconSvgElement;
  label: string;
  className?: string;
}) {
  return (
    <button
      type="button"
      onClick={onClick}
      disabled={disabled}
      aria-pressed={pressed}
      title={label}
      className={`inline-flex size-8 items-center justify-center rounded-md border text-sm transition-colors disabled:opacity-40 @md:size-auto @md:px-2.5 @md:py-1 ${className} ${
        pressed ? 'border-fd-primary/50 bg-fd-accent' : 'border-fd-border bg-fd-background hover:bg-fd-accent'
      }`}
    >
      <HugeiconsIcon icon={icon} className="size-4 @md:hidden" aria-hidden="true" />
      <span className="@max-md:sr-only">{label}</span>
    </button>
  );
}

/** Split the Arguments field like a shell would, minus escapes: spaces separate, "quotes" group. */
function splitArgs(text: string): string[] {
  return [...text.matchAll(/"([^"]*)"|(\S+)/g)].map((m) => m[1] ?? m[2]);
}
