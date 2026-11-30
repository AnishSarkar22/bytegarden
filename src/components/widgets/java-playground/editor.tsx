import { useEffect, useRef, useState } from 'react';
import { EditorState } from '@codemirror/state';
import { EditorView, keymap, lineNumbers, drawSelection, highlightActiveLine } from '@codemirror/view';
import { defaultKeymap, history, historyKeymap, indentWithTab } from '@codemirror/commands';
import { bracketMatching, indentOnInput, indentUnit, syntaxHighlighting } from '@codemirror/language';
import { java } from '@codemirror/lang-java';
import { classHighlighter } from '@lezer/highlight';

// Token colours come from the .tok-* rules in global.css, so they follow light and dark mode.
const theme = EditorView.theme({
  '&': { fontSize: '13px', backgroundColor: 'transparent' },
  '&.cm-focused': { outline: 'none' },
  '.cm-scroller': { fontFamily: 'var(--default-mono-font-family, ui-monospace, monospace)', lineHeight: '1.6' },
  '.cm-content': { padding: '12px 0', caretColor: 'var(--color-fd-foreground)' },
  // The gutter stays put while long lines scroll sideways, so it needs a solid background
  // (the same as the editor's) or the code shows through the line numbers.
  '.cm-gutters': { backgroundColor: 'var(--color-fd-card)', border: 'none', color: 'var(--color-fd-muted-foreground)' },
  '.cm-lineNumbers .cm-gutterElement': { padding: '0 12px 0 16px', opacity: '0.6' },
  '&.cm-focused .cm-activeLine': { backgroundColor: 'color-mix(in oklab, var(--color-fd-primary) 6%, transparent)' },
  '.cm-activeLine': { backgroundColor: 'transparent' },
  '.cm-activeLineGutter': { backgroundColor: 'transparent' },
  '.cm-cursor': { borderLeftColor: 'var(--color-fd-foreground)' },
  '&.cm-focused .cm-selectionBackground, .cm-selectionBackground, ::selection': {
    backgroundColor: 'color-mix(in oklab, var(--color-fd-primary) 25%, transparent) !important',
  },
  '.cm-matchingBracket': { backgroundColor: 'color-mix(in oklab, var(--color-fd-primary) 20%, transparent)', outline: 'none' },
});

export function JavaEditor({
  initial,
  onChange,
  onRun,
  label,
}: {
  initial: string;
  onChange: (code: string) => void;
  onRun: () => void;
  label: string;
}) {
  const host = useRef<HTMLDivElement>(null);
  const [mounted, setMounted] = useState(false);
  // keep the latest callbacks without rebuilding the editor
  const cb = useRef({ onChange, onRun });
  cb.current = { onChange, onRun };

  useEffect(() => {
    const view = new EditorView({
      parent: host.current!,
      state: EditorState.create({
        doc: initial,
        extensions: [
          lineNumbers(),
          highlightActiveLine(),
          drawSelection(),
          history(),
          indentOnInput(),
          bracketMatching(),
          indentUnit.of('    '),
          java(),
          syntaxHighlighting(classHighlighter),
          keymap.of([
            { key: 'Mod-Enter', run: () => (cb.current.onRun(), true) },
            indentWithTab,
            ...defaultKeymap,
            ...historyKeymap,
          ]),
          EditorView.contentAttributes.of({ 'aria-label': label }),
          EditorView.updateListener.of((u) => {
            if (u.docChanged) cb.current.onChange(u.state.doc.toString());
          }),
          theme,
        ],
      }),
    });
    setMounted(true);
    return () => view.destroy();
    // Only a new starting text rebuilds the editor. The label follows the file name, which changes
    // as the reader renames the class, and rebuilding then would throw away their edits.
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [initial]);

  return (
    <div className="relative max-h-112 overflow-auto">
      {/* Shown before the editor loads (and without JavaScript) */}
      {!mounted && (
        <pre className="m-0 overflow-x-auto bg-transparent px-4 py-3 font-mono text-[13px] leading-[1.6]">{initial}</pre>
      )}
      <div ref={host} />
    </div>
  );
}
