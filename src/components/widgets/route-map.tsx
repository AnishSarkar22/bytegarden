import type { CourseRoute, Station } from '@/lib/route';
import { useDone } from '@/lib/progress';

/**
 * A course's route as a metro map: each section is a coloured line, each note a numbered station.
 * Wide containers get a snaking SVG map, narrow ones a vertical list (switched by a container
 * query, so there's no layout flash). Stations fill in when their note is marked as done.
 */

// Line colours, in section order. Mid-tone, so they read on light and dark backgrounds
// and dark pill text stays legible on them.
const COLORS = ['#4f8ff7', '#f59a3c', '#e0b12a', '#ec5c97', '#9a79f5', '#2fb37a', '#26b3d1', '#ef6b57', '#8f9bb0'];
const PILL_TEXT = '#0b0f17';

interface Stop extends Station {
  n: number;
  color: string;
  section: number;
  /** drawn bigger: the two ends of the route, and where the line changes colour */
  big: boolean;
}

function stops(route: CourseRoute): Stop[] {
  const out: Stop[] = [];
  route.sections.forEach((section, si) =>
    section.stations.forEach((st, i) =>
      out.push({
        ...st,
        n: out.length + 1,
        color: COLORS[si % COLORS.length],
        section: si,
        big: i === section.stations.length - 1,
      }),
    ),
  );
  if (out.length) out[0].big = true;
  return out;
}

/** A section of one station with the same name (like Practice problems) needs no label of its own */
const hasLabel = (section: CourseRoute['sections'][number]) =>
  !(section.stations.length === 1 && section.stations[0].title.toLowerCase() === section.title.toLowerCase());

export function RouteMap({ route }: { route: CourseRoute }) {
  const done = useDone();
  const all = stops(route);
  const count = all.filter((s) => done.has(s.url)).length;
  const next = all.find((s) => !done.has(s.url));

  return (
    <section aria-label="Course route map" className="not-prose @container mt-8">
      <div className="mb-4 flex flex-wrap items-end justify-between gap-x-6 gap-y-2">
        <div>
          <h2 className="text-xl font-extrabold uppercase tracking-wide">Route map</h2>
          <p className="text-sm text-fd-muted-foreground">
            {count} of {all.length} notes done
          </p>
        </div>
        {next && (
          <a
            href={next.url}
            className="rounded-lg bg-fd-primary px-3.5 py-2 text-sm font-medium text-fd-primary-foreground hover:opacity-90"
          >
            {count === 0 ? 'Start' : 'Continue'}: {next.title} →
          </a>
        )}
      </div>
      <div
        className="mb-5 h-1.5 overflow-hidden rounded-full bg-fd-muted"
        role="progressbar"
        aria-label="Notes done"
        aria-valuemin={0}
        aria-valuemax={all.length}
        aria-valuenow={count}
      >
        <div className="h-full rounded-full bg-fd-primary transition-[width]" style={{ width: `${(100 * count) / all.length}%` }} />
      </div>

      <div className="hidden rounded-2xl border bg-fd-card p-3 @2xl:block">
        <WideMap route={route} stops={all} done={done} />
      </div>
      <NarrowMap route={route} stops={all} done={done} />
    </section>
  );
}

interface MapProps {
  route: CourseRoute;
  stops: Stop[];
  done: ReadonlySet<string>;
}

// ---- wide: a line that snakes left to right, then right to left, one row at a time ----

const PER_ROW = 6;
const GAP = 150; // between stations
const MX = 95; // side margin, room for the U-turns
const ROW_H = 180;
const Y0 = 78; // first row's line
const W = MX * 2 + GAP * (PER_ROW - 1);
const LABEL = 17; // label font size, in viewBox units
const LINE = 20;

/** Break a title into at most 3 lines that fit between two stations */
function wrap(title: string, max = 14): string[] {
  const lines: string[] = [];
  for (const word of title.split(/\s+/)) {
    const last = lines.at(-1);
    if (last !== undefined && (last + ' ' + word).length <= max) lines[lines.length - 1] = last + ' ' + word;
    else lines.push(word);
  }
  return lines.length > 3 ? [...lines.slice(0, 2), lines.slice(2).join(' ')] : lines;
}

function WideMap({ route, stops, done }: MapProps) {
  const rows = Math.ceil(stops.length / PER_ROW);
  const H = Y0 + (rows - 1) * ROW_H + 110;
  const pos = stops.map((_, i) => {
    const row = Math.floor(i / PER_ROW);
    const col = i % PER_ROW;
    return { row, x: MX + (row % 2 === 0 ? col : PER_ROW - 1 - col) * GAP, y: Y0 + row * ROW_H };
  });

  // The line starts at the first station and ends at the last, nothing sticks out past them
  const segments: { d: string; color: string }[] = [];
  for (let i = 0; i < pos.length - 1; i++) {
    const a = pos[i];
    const b = pos[i + 1];
    const right = a.row % 2 === 0; // this row runs left to right, so it turns on the right
    const d =
      a.row === b.row
        ? `M ${a.x} ${a.y} H ${b.x}`
        : `M ${a.x} ${a.y} a ${ROW_H / 2} ${ROW_H / 2} 0 0 ${right ? 1 : 0} 0 ${ROW_H} H ${b.x}`;
    segments.push({ d, color: stops[i + 1].color });
  }

  // A section's name sits above its stations, in the row holding most of them
  const pills = route.sections.flatMap((section, si) => {
    if (!hasLabel(section)) return [];
    const byRow = new Map<number, number[]>();
    stops.forEach((s, i) => {
      if (s.section === si) byRow.set(pos[i].row, [...(byRow.get(pos[i].row) ?? []), pos[i].x]);
    });
    const [row, xs] = [...byRow.entries()].sort((a, b) => b[1].length - a[1].length)[0];
    const label = section.title.toUpperCase();
    return [
      {
        label,
        color: COLORS[si % COLORS.length],
        x: (Math.min(...xs) + Math.max(...xs)) / 2,
        y: Y0 + row * ROW_H - 52,
        w: label.length * 9.4 + 26,
      },
    ];
  });

  return (
    <svg viewBox={`0 0 ${W} ${H}`} className="block h-auto w-full text-fd-foreground" role="group" aria-label="Route map">
      {segments.map((s, i) => (
        <path key={i} d={s.d} stroke={s.color} strokeWidth={10} fill="none" strokeLinecap="round" />
      ))}
      {pills.map((p) => (
        <g key={p.label} aria-hidden="true">
          <rect x={p.x - p.w / 2} y={p.y - 14} width={p.w} height={28} rx={4} fill={p.color} />
          <text x={p.x} y={p.y + 5} textAnchor="middle" fontSize={13} fontWeight={800} letterSpacing={1.2} fill={PILL_TEXT}>
            {p.label}
          </text>
        </g>
      ))}
      {stops.map((s, i) => {
        const { x, y } = pos[i];
        const isDone = done.has(s.url);
        return (
          <a key={s.url} href={s.url} className="group outline-none" aria-label={`${s.n}. ${s.title}${isDone ? ' (done)' : ''}`}>
            <circle
              cx={x}
              cy={y}
              r={s.big ? 19 : 15}
              strokeWidth={4}
              className={`stroke-current transition-[stroke-width] group-hover:stroke-6 group-focus-visible:stroke-fd-primary group-focus-visible:stroke-6 ${isDone ? 'fill-current' : 'fill-fd-card'}`}
            />
            <text x={x} y={y + 4.5} textAnchor="middle" fontSize={12} fontWeight={700} className={isDone ? 'fill-fd-card' : 'fill-current'}>
              {s.n}
            </text>
            <text
              x={x}
              y={y + 44}
              textAnchor="middle"
              fontSize={LABEL}
              fontWeight={600}
              className={`group-hover:underline ${isDone ? 'fill-fd-muted-foreground' : 'fill-current'}`}
            >
              {wrap(s.title).map((line, li) => (
                <tspan key={li} x={x} dy={li === 0 ? 0 : LINE}>
                  {line}
                </tspan>
              ))}
            </text>
          </a>
        );
      })}
    </svg>
  );
}

// ---- narrow: one continuous vertical line, section labels beside it ----

type Row = { kind: 'label'; section: number } | { kind: 'stop'; index: number };

/** A piece of the line in a row's left column: its top half, bottom half or full height */
function Track({ color, part }: { color?: string; part: 'top' | 'bottom' | 'full' }) {
  if (!color) return null;
  const pos = part === 'top' ? 'top-0 h-1/2' : part === 'bottom' ? 'top-1/2 bottom-0' : 'inset-y-0';
  return <span aria-hidden="true" className={`absolute left-3.75 w-1.5 ${pos}`} style={{ background: color }} />;
}

function NarrowMap({ route, stops, done }: MapProps) {
  const rows: Row[] = [];
  route.sections.forEach((section, si) => {
    if (hasLabel(section)) rows.push({ kind: 'label', section: si });
    stops.forEach((s, i) => s.section === si && rows.push({ kind: 'stop', index: i }));
  });
  const lastIndex = stops.length - 1;

  return (
    <ol className="@2xl:hidden">
      {rows.map((row, ri) => {
        if (row.kind === 'label') {
          const color = COLORS[row.section % COLORS.length];
          // the line runs past a label into its section, except before the first station
          const runsThrough = rows.slice(0, ri).some((r) => r.kind === 'stop');
          return (
            <li key={`label-${row.section}`} aria-hidden="true" className="relative flex items-center gap-3 pt-4 pb-2">
              <span className="w-9 shrink-0" />
              <Track color={runsThrough ? color : undefined} part="full" />
              <span
                className="rounded px-2.5 py-1 text-xs font-extrabold uppercase tracking-wider"
                style={{ background: color, color: PILL_TEXT }}
              >
                {route.sections[row.section].title}
              </span>
            </li>
          );
        }

        const i = row.index;
        const s = stops[i];
        const isDone = done.has(s.url);
        const end = i === 0 ? 'Start' : i === lastIndex ? 'Finish' : undefined;
        return (
          <li key={s.url} className="relative">
            <Track color={i > 0 ? s.color : undefined} part="top" />
            <Track color={i < lastIndex ? stops[i + 1].color : undefined} part="bottom" />
            <a href={s.url} className="group relative flex min-h-11 items-center gap-3 py-1 outline-none">
              <span className="grid w-9 shrink-0 place-items-center">
                <span
                  className={`grid shrink-0 place-items-center rounded-full border-[3px] border-fd-foreground text-xs font-bold group-focus-visible:border-fd-primary ${
                    s.big ? 'size-9' : 'size-7'
                  } ${isDone ? 'bg-fd-foreground text-fd-background' : 'bg-fd-background'}`}
                >
                  {s.n}
                </span>
              </span>
              <span className={`font-medium group-hover:underline ${isDone ? 'text-fd-muted-foreground' : ''}`}>
                {s.title}
                {isDone && <span className="sr-only"> (done)</span>}
              </span>
              {end && (
                <span className="shrink-0 rounded-full bg-fd-primary px-2.5 py-0.5 text-xs font-semibold text-fd-primary-foreground">
                  {end}
                </span>
              )}
            </a>
          </li>
        );
      })}
    </ol>
  );
}
