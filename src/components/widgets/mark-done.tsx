import { setDone, useDone } from '@/lib/progress';

/** The end of a note: mark it as done, which fills in its station on the course's route map */
export function MarkDone({ url, courseUrl }: { url: string; courseUrl: string }) {
  const done = useDone().has(url);

  return (
    <div className="not-prose mt-12 flex flex-wrap items-center justify-between gap-3 rounded-xl border bg-fd-card px-4 py-3">
      <p className="text-sm text-fd-muted-foreground">
        {done ? 'You marked this note as done.' : 'Finished this note?'}{' '}
        <a href={courseUrl} className="font-medium text-fd-foreground underline underline-offset-4">
          See the route map
        </a>
      </p>
      <button
        type="button"
        aria-pressed={done}
        onClick={() => setDone(url, !done)}
        className={
          done
            ? 'rounded-lg border px-3.5 py-1.5 text-sm font-medium hover:bg-fd-accent'
            : 'rounded-lg bg-fd-primary px-3.5 py-1.5 text-sm font-medium text-fd-primary-foreground hover:opacity-90'
        }
      >
        {done ? '✓ Done · Undo' : 'Mark as done'}
      </button>
    </div>
  );
}
