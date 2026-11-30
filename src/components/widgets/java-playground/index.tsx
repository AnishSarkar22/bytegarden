import { useMemo, useRef, useState } from 'react';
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
 */
export function JavaPlayground({
  code,
  stdin = '',
  args,
  runnable = true,
  note,
}: {
  code: string;
  stdin?: string;
  args?: string;
  runnable?: boolean;
  note?: string;
}) {
  const original = code.replace(/\s+$/, '');
  const [source, setSource] = useState(original);
  const [input, setInput] = useState(stdin);
  const [argText, setArgText] = useState(args ?? '');
  const [copied, setCopied] = useState(false);
  const [showInput, setShowInput] = useState(stdin !== '' || /System\.in\b/.test(code));
  const [output, setOutput] = useState('');
  const [status, setStatus] = useState<Status>({ kind: 'idle' });
  const [editorKey, setEditorKey] = useState(0);
  const busy = status.kind === 'busy';
  const busyRef = useRef(false);

  // follows the code as it's edited, falling back to the last name that could be worked out
  const lastName = useRef('Main.java');
  const fileName = useMemo(() => {
    try {
      lastName.current = analyze(source).fileName;
    } catch {}
    return lastName.current;
  }, [source]);

  async function run() {
    if (busyRef.current) return;
    busyRef.current = true;
    const started = performance.now();
    setOutput('');
    setStatus({ kind: 'busy', phase: 'compiling', since: started });
    try {
      const result = await runJava(
        source,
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
    setSource(original);
    setInput(stdin);
    setArgText(args ?? '');
    setEditorKey((k) => k + 1);
  }

  async function copy() {
    await navigator.clipboard.writeText(source);
    setCopied(true);
    setTimeout(() => setCopied(false), 1500);
  }

  const edited = source !== original;
  const failed = status.kind === 'error' || (status.kind === 'done' && status.result.exitCode !== 0);

  return (
    <div className="not-prose my-6 overflow-hidden rounded-xl border border-fd-border bg-fd-card text-fd-card-foreground">
      <div className="flex items-center gap-2 border-b border-fd-border px-3 py-2">
        <span className="font-mono text-sm text-fd-muted-foreground">{fileName}</span>
        {edited && <span className="text-xs text-fd-muted-foreground">(edited)</span>}
        <div className="ms-auto flex items-center gap-1.5">
          <ToolbarButton onClick={copy}>{copied ? 'Copied' : 'Copy'}</ToolbarButton>
          {runnable && (
            <ToolbarButton onClick={() => setShowInput((v) => !v)} pressed={showInput}>
              Input
            </ToolbarButton>
          )}
          <ToolbarButton onClick={reset} disabled={!edited || busy}>
            Reset
          </ToolbarButton>
          {runnable && (
          <button
            type="button"
            onClick={run}
            disabled={busy}
            title="Run (Ctrl/⌘ + Enter)"
            className="inline-flex items-center gap-1.5 rounded-md bg-fd-primary px-3 py-1 text-sm font-medium text-fd-primary-foreground transition-opacity hover:opacity-90 disabled:opacity-60"
          >
            <svg viewBox="0 0 16 16" className="size-3.5" fill="currentColor" aria-hidden="true">
              <path d="M4 2.5v11a.5.5 0 0 0 .77.42l8.5-5.5a.5.5 0 0 0 0-.84l-8.5-5.5A.5.5 0 0 0 4 2.5z" />
            </svg>
            {busy ? 'Running' : 'Run'}
          </button>
          )}
        </div>
      </div>

      <div className="bg-fd-card">
        <JavaEditor
          key={editorKey}
          initial={original}
          onChange={setSource}
          onRun={runnable ? run : () => {}}
          label={`Java code: ${fileName}`}
        />
      </div>

      {runnable && args !== undefined && (
        <label className="flex items-center gap-2 border-t border-fd-border px-3 py-2">
          <span className="shrink-0 text-xs text-fd-muted-foreground">Arguments</span>
          <input
            value={argText}
            onChange={(e) => setArgText(e.target.value)}
            spellCheck={false}
            className="w-full rounded-md border border-fd-border bg-fd-background px-2 py-1 font-mono text-[13px]"
          />
        </label>
      )}

      {!runnable && (
        <p className="m-0 border-t border-fd-border px-3 py-2 text-xs text-fd-muted-foreground">
          {note ? `${note} ` : ''}Run it on your computer with <code className="font-mono">java {fileName}</code>.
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
            className="w-full resize-y rounded-md border border-fd-border bg-fd-background px-2 py-1.5 font-mono text-[13px]"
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

      <div className="flex items-center justify-between border-t border-fd-border px-3 py-1.5 text-[11px] text-fd-muted-foreground">
        {runnable ? (
          <>
            <span>Runs in your browser with Java 21. Ctrl/⌘ + Enter to run.</span>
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

function ToolbarButton({
  children,
  onClick,
  disabled,
  pressed,
}: {
  children: React.ReactNode;
  onClick: () => void;
  disabled?: boolean;
  pressed?: boolean;
}) {
  return (
    <button
      type="button"
      onClick={onClick}
      disabled={disabled}
      aria-pressed={pressed}
      className={`rounded-md border px-2.5 py-1 text-sm transition-colors disabled:opacity-40 ${
        pressed ? 'border-fd-primary/50 bg-fd-accent' : 'border-fd-border bg-fd-background hover:bg-fd-accent'
      }`}
    >
      {children}
    </button>
  );
}

/** Split the Arguments field like a shell would, minus escapes: spaces separate, "quotes" group. */
function splitArgs(text: string): string[] {
  return [...text.matchAll(/"([^"]*)"|(\S+)/g)].map((m) => m[1] ?? m[2]);
}
