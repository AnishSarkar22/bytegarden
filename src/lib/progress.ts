import { useSyncExternalStore } from 'react';

/**
 * Which notes the reader marked as done, by page URL. Kept in localStorage, so it's per browser.
 * The map and the "Mark as done" button are separate islands; they share this module, and the
 * `storage` event keeps other open tabs in step.
 */
const KEY = 'bytegarden:done';
const empty: ReadonlySet<string> = new Set();
const listeners = new Set<() => void>();

let cachedRaw: string | null = null;
let cached: ReadonlySet<string> = empty;

function read(): ReadonlySet<string> {
  let raw: string | null = null;
  try {
    raw = localStorage.getItem(KEY);
  } catch {
    return empty; // storage blocked (some private modes)
  }
  if (raw !== cachedRaw) {
    cachedRaw = raw;
    try {
      const list: unknown = JSON.parse(raw ?? '[]');
      cached = new Set(Array.isArray(list) ? list.filter((x): x is string => typeof x === 'string') : []);
    } catch {
      cached = empty;
    }
  }
  return cached;
}

function subscribe(listener: () => void) {
  listeners.add(listener);
  const onStorage = (e: StorageEvent) => {
    if (e.key === KEY) listener();
  };
  window.addEventListener('storage', onStorage);
  return () => {
    listeners.delete(listener);
    window.removeEventListener('storage', onStorage);
  };
}

/** The set of done note URLs. Empty on the server and during hydration, then the saved state. */
export function useDone(): ReadonlySet<string> {
  return useSyncExternalStore(subscribe, read, () => empty);
}

export function setDone(url: string, done: boolean) {
  const next = new Set(read());
  if (done) next.add(url);
  else next.delete(url);
  try {
    localStorage.setItem(KEY, JSON.stringify([...next]));
  } catch {
    return;
  }
  listeners.forEach((listener) => listener());
}
