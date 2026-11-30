import { useEffect, useState } from 'react';

type Op = '&' | '|' | '^' | '~' | '<<' | '>>' | '>>>';

const OPS: { op: Op; name: string; explain: string }[] = [
  { op: '&', name: 'AND', explain: 'A result bit is 1 only where both a and b have a 1.' },
  { op: '|', name: 'OR', explain: 'A result bit is 1 where a or b (or both) have a 1.' },
  { op: '^', name: 'XOR', explain: 'A result bit is 1 where exactly one of a and b has a 1.' },
  { op: '~', name: 'NOT', explain: 'Every bit of a is flipped. Because of two’s complement, ~a equals -a - 1.' },
  { op: '<<', name: 'Left shift', explain: 'Bits move left by n places and 0s fill in from the right. Each step doubles the value until bits fall off the end.' },
  { op: '>>', name: 'Right shift', explain: 'Bits move right by n places. The sign bit is copied in from the left, so negative numbers stay negative.' },
  { op: '>>>', name: 'Unsigned right shift', explain: '0s always fill in from the left, even for negative numbers. Make a negative to see how this differs from >>.' },
];

const BITS = 32;
const isUnary = (op: Op) => op === '~';
const isShift = (op: Op) => op === '<<' || op === '>>' || op === '>>>';

// JavaScript bitwise operators work on 32-bit signed ints, just like Java's int.
// The one difference is >>>, which JS returns as unsigned, so `| 0` brings it back to an int.
function apply(op: Op, a: number, b: number, n: number): number {
  switch (op) {
    case '&': return a & b;
    case '|': return a | b;
    case '^': return a ^ b;
    case '~': return ~a;
    case '<<': return a << n;
    case '>>': return a >> n;
    case '>>>': return (a >>> n) | 0;
  }
}

const bitAt = (x: number, i: number) => (x >>> i) & 1;
const toInt = (x: number) => Math.trunc(x) | 0;

export function BitPlayground() {
  const [a, setA] = useState(12);
  const [b, setB] = useState(10);
  const [n, setN] = useState(2);
  const [op, setOp] = useState<Op>('&');

  const result = apply(op, a, b, n);
  const info = OPS.find((o) => o.op === op)!;
  const expr = isUnary(op) ? '~a' : isShift(op) ? `a ${op} ${n}` : `a ${op} b`;

  return (
    <div className="not-prose my-6 rounded-xl border border-fd-border bg-fd-card p-4 text-fd-card-foreground">
      <div className="mb-4 flex flex-wrap gap-1.5" role="radiogroup" aria-label="Operator">
        {OPS.map((o) => (
          <button
            key={o.op}
            type="button"
            role="radio"
            aria-checked={op === o.op}
            title={o.name}
            onClick={() => setOp(o.op)}
            className={`rounded-md border px-3 py-1.5 font-mono text-sm transition-colors sm:py-1 ${
              op === o.op
                ? 'border-fd-primary bg-fd-primary text-fd-primary-foreground'
                : 'border-fd-border bg-fd-background hover:bg-fd-accent'
            }`}
          >
            {o.op}
          </button>
        ))}
      </div>

      <div className="space-y-2">
        <BitRow label="a" value={a} onChange={setA} />
        {!isUnary(op) && !isShift(op) && <BitRow label="b" value={b} onChange={setB} />}
        {isShift(op) && (
          <label className="flex items-center gap-3 py-1 text-sm">
            <span className="w-14 shrink-0 font-mono text-fd-muted-foreground">n = {n}</span>
            <input
              type="range"
              min={0}
              max={31}
              value={n}
              onChange={(e) => setN(Number(e.target.value))}
              className="w-full max-w-xs accent-(--color-fd-primary)"
              aria-label="Shift distance n"
            />
          </label>
        )}
        <div className="border-t border-dashed border-fd-border pt-2">
          <BitRow label={expr} value={result} highlight />
        </div>
      </div>

      <p className="mt-4 text-sm text-fd-muted-foreground">
        <span className="font-medium text-fd-foreground">{info.name}.</span> {info.explain}
      </p>
      <pre className="mt-3 overflow-x-auto rounded-lg bg-fd-muted px-3 py-2 font-mono text-sm">
        int result = {expr}; <span className="text-fd-muted-foreground">// {result}</span>
      </pre>
    </div>
  );
}

function BitRow({
  label,
  value,
  onChange,
  highlight = false,
}: {
  label: string;
  value: number;
  onChange?: (v: number) => void;
  highlight?: boolean;
}) {
  const groups = [3, 2, 1, 0]; // bytes, most significant first

  // Wide screens: label, bits, value on one line. Phones: label and value on top, bits below
  // (via `order`), so the value sits next to its name instead of under four rows of bits.
  return (
    <div className="flex flex-wrap items-center gap-x-3 gap-y-1.5">
      <span
        className={`w-14 shrink-0 truncate font-mono text-sm ${highlight ? 'font-semibold' : 'text-fd-muted-foreground'}`}
        title={label}
      >
        {label}
      </span>
      <div className="order-last flex w-full flex-wrap gap-x-2 gap-y-1 sm:order-0 sm:w-auto">
        {groups.map((g) => (
          <div key={g} className="flex gap-0.5">
            {Array.from({ length: 8 }, (_, k) => {
              const i = g * 8 + (7 - k);
              const bit = bitAt(value, i);
              // bigger cells on phones so each bit is easy to tap
              const cls = `flex h-8 w-7 items-center justify-center rounded font-mono text-xs sm:h-7 sm:w-5 ${
                bit
                  ? highlight
                    ? 'bg-fd-primary text-fd-primary-foreground'
                    : 'bg-fd-primary/80 text-fd-primary-foreground'
                  : 'bg-fd-muted text-fd-muted-foreground'
              } ${i === BITS - 1 ? 'ring-1 ring-fd-border ring-inset' : ''}`;
              return onChange ? (
                <button
                  key={i}
                  type="button"
                  className={`${cls} cursor-pointer hover:opacity-80`}
                  aria-label={`${label} bit ${i}${i === BITS - 1 ? ' (sign bit)' : ''}: ${bit}`}
                  aria-pressed={bit === 1}
                  onClick={() => onChange((value ^ (1 << i)) | 0)}
                >
                  {bit}
                </button>
              ) : (
                <span key={i} className={cls}>
                  {bit}
                </span>
              );
            })}
          </div>
        ))}
      </div>
      {onChange ? (
        <NumberField value={value} onChange={onChange} label={label} />
      ) : (
        <span className="ms-auto w-28 text-end font-mono text-sm font-semibold tabular-nums sm:ms-0 sm:text-start">{value}</span>
      )}
    </div>
  );
}

function NumberField({ value, onChange, label }: { value: number; onChange: (v: number) => void; label: string }) {
  // Keep the typed text separately so in-between states like "-" don't get wiped.
  const [text, setText] = useState(String(value));
  useEffect(() => {
    if (Number(text) !== value) setText(String(value));
  }, [value]); // eslint-disable-line react-hooks/exhaustive-deps

  return (
    <input
      type="text"
      inputMode="numeric"
      aria-label={`Value of ${label}`}
      value={text}
      onChange={(e) => {
        const t = e.target.value;
        setText(t);
        const num = Number(t);
        if (t.trim() !== '' && Number.isFinite(num)) onChange(toInt(num));
      }}
      className="ms-auto w-28 rounded-md border border-fd-border bg-fd-background px-2 py-1 font-mono text-base tabular-nums sm:ms-0 sm:text-sm"
    />
  );
}
