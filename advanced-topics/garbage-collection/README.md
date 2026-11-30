# Garbage Collection

- **Garbage collection (GC)** is how Java frees heap memory automatically
- You create objects with `new`, but you never delete them. The **garbage collector** finds objects the program can no longer use and reclaims their memory
- It prevents bugs like freeing memory twice or using memory after it was freed, but it does **not** prevent every memory leak
- Basics of the heap and the stack are in [Stack and Heap Memory](../../core-concepts/memory/README.md)

## Reachability

The GC doesn't ask "is this object still needed?". It asks "can the program still reach it?".

- **GC roots** are references the JVM knows are live. The main ones:
  - Local variables and parameters in the stack frames of running threads
  - Static fields of loaded classes
  - Running threads themselves
  - References held by native (JNI) code
- An object is **reachable** if there is a chain of references from a GC root to it
- An object that isn't reachable is **eligible for garbage collection**

An object usually becomes unreachable when:

- The only reference to it is set to `null`
- The only reference to it is reassigned to another object
- The method holding the only reference returns, so its stack frame is gone
- It is only part of a **cycle**: objects pointing to each other, with nothing reachable pointing to any of them

```java
Box x = new Box("X");
Box y = new Box("Y");
x.other = y;
y.other = x;
x = null;
y = null; // X and Y still point to each other, but both are now eligible
```

For each case, see [this code](Reachability.java).

> NOTE: Eligible doesn't mean collected. **When** (or whether) the GC runs is up to the JVM. A program that exits early may never collect some of its garbage.

> NOTE: Java's GC does not use reference counting, so cycles are not a problem.

## How a Collector Works

HotSpot's collectors are **tracing** collectors. They all build on the same basic idea:

1. **Mark:** start from the GC roots and mark every object that can be reached
2. **Reclaim:** everything not marked is garbage. Depending on the collector, its memory is either **swept** (recorded as free) or the live objects are **copied** out so the whole area can be reused
3. **Compact:** move live objects together so free memory is one big block, not many small gaps

- While some of this work runs, the collector may stop all application threads. This is a **stop-the-world pause**
- Collectors differ mainly in how much work they do during pauses and how much they do **concurrently**, while your program keeps running

### Generations

- Most objects die young: temporary strings, iterators, objects used for one calculation
- So most HotSpot collectors split the heap into **generations**:
  - **Young generation:** where new objects are created. Collected often, and quickly, because most of it is garbage
  - **Old generation:** objects that survived several young collections are **promoted** here. Collected less often
- In HotSpot, the young generation is further split into **Eden** (where objects are created) and two **survivor** spaces (where live objects are copied between collections)
- How many collections an object survives before promotion is limited by `-XX:MaxTenuringThreshold` (15 by default in HotSpot)

> NOTE: G1 divides the heap into many equal-size **regions**, and each region plays the role of Eden, survivor or old. The idea of generations is the same.

## Collectors in HotSpot

| Collector          | Flag                     | Good for                                                               |
| ------------------ | ------------------------ | ---------------------------------------------------------------------- |
| **Serial**         | `-XX:+UseSerialGC`       | Small heaps, single-CPU machines, small tools. One GC thread           |
| **Parallel**       | `-XX:+UseParallelGC`     | Batch jobs where total throughput matters more than pause length       |
| **G1** (default)   | `-XX:+UseG1GC`           | General use: balances throughput and pause times                       |
| **ZGC**            | `-XX:+UseZGC`            | Very short pauses (typically under a millisecond), even with huge heaps |
| **Shenandoah**     | `-XX:+UseShenandoahGC`   | Very short pauses, similar goals to ZGC                                |

- **G1** has been the default since Java 9. On a small machine (fewer than 2 CPUs or less than about 1.8 GB of memory), the JVM picks Serial instead
- **Parallel** was the default up to Java 8
- **ZGC** is production-ready since Java 15 and generational since Java 21 (the only mode since Java 24)
- **Shenandoah** is production-ready since Java 15, but it is **not included in Oracle JDK builds**. It's in builds such as Eclipse Temurin and Red Hat's
- The old **CMS** collector was removed in Java 14

> NOTE: For learning and most programs, keep the default (G1). Change collector only after measuring a real problem.

## Watching the GC

Run a program with `-Xlog:gc` (since Java 9) to print a line for every collection. For example, with [this code](GarbageMaker.java):

```bash
java -Xmx64m -Xlog:gc GarbageMaker
```

```text
[0.004s][info][gc] Using G1
[0.017s][info][gc] GC(0) Pause Young (Normal) (G1 Evacuation Pause) 35M->1M(64M) 0.283ms
[0.017s][info][gc] GC(1) Pause Young (Normal) (G1 Evacuation Pause) 30M->1M(64M) 0.152ms
...
Allocated 200 MB in total
```

- `Pause Young`: a young-generation collection
- `35M->1M(64M)`: heap use went from 35 MB to 1 MB, out of 64 MB in total. Nearly everything was garbage
- `0.283ms`: how long the pause took

> NOTE: The output above is from one run on JDK 25. Timings, sizes and the number of collections change between runs, machines and JDK versions.

Other useful tools that come with the JDK:

- `jcmd <pid> GC.heap_info`: shows heap usage of a running program (find the pid with `jcmd` alone)
- `jstat -gc <pid> 1000`: prints GC statistics every second
- **VisualVM** (separate download): graphs heap usage and GC activity live

Common heap and GC flags:

| Flag                         | Meaning                                                      |
| ---------------------------- | ------------------------------------------------------------ |
| `-Xms512m`                   | Starting heap size                                           |
| `-Xmx2g`                     | Maximum heap size                                            |
| `-XX:+UseG1GC` (etc.)        | Choose the collector                                         |
| `-XX:MaxGCPauseMillis=100`   | Pause-time goal for G1 (a target, not a promise; default 200) |
| `-Xlog:gc`                   | Log each collection                                          |

## `System.gc()`

- `System.gc()` only **suggests** that the JVM run a collection. The JVM may ignore it (for example with `-XX:+DisableExplicitGC`)
- In normal code you don't need it. The JVM decides better when to collect
- It's fine in small experiments like the ones in this note, but never rely on it for correctness

## Reference Types

Normal variables are **strong references**. The `java.lang.ref` package has weaker kinds, which let the GC collect an object even though you still have a reference object pointing to it:

| Type                   | Cleared when                                                   | `get()` returns            | Typical use                            |
| ---------------------- | -------------------------------------------------------------- | -------------------------- | -------------------------------------- |
| **Strong** (normal)    | Never, while reachable                                         | (no `get()`, it's a variable) | Everyday code                       |
| **`SoftReference`**    | The GC may clear it when memory is low                         | The object, or `null`      | Memory-sensitive caches                |
| **`WeakReference`**    | At the next GC that finds it only weakly reachable             | The object, or `null`      | Data attached to objects you don't own |
| **`PhantomReference`** | Enqueued when the object is about to be reclaimed              | Always `null`              | Cleanup after collection (`Cleaner`)   |

```java
WeakReference<byte[]> weak = new WeakReference<>(weakData);
System.out.println(weak.get() != null); // true (weakData still holds it strongly)
weakData = null;
System.gc();
System.out.println(weak.get());         // typically null now, but not guaranteed
```

For all four, see [this code](ReferenceTypes.java).

> NOTE: An object is only as collectable as its **strongest** path. If one object has both a soft and a weak reference, it is softly reachable, so the weak reference is not cleared either.

> NOTE: The JVM guarantees that all softly reachable objects are cleared before it throws `OutOfMemoryError`.

### `WeakHashMap`

- A `Map` whose **keys** are held by weak references
- When a key is no longer strongly reachable anywhere else, its entry disappears from the map after a GC
- Useful for attaching extra data to objects without keeping those objects alive
- Only the keys are weak. If a **value** refers to its own key, the entry is never removed

## Memory Leaks in Java

- In Java, a **memory leak** means objects stay **reachable** even though the program will never use them again
- The GC can't help, because from its point of view they are still in use
- Over time the heap fills up and the program ends with `OutOfMemoryError`

Common causes:

- **Collections that only grow**, especially in `static` fields: caches with no limit, lists you only add to
- **Listeners and callbacks** that are registered but never unregistered
- **`ThreadLocal` values** in thread pools: pool threads live for a long time, so their values do too unless you call `remove()`
- **Inner class instances** (non-static) kept alive somewhere: each one can hold a hidden reference to its outer object, keeping it alive too. (Since Java 18, javac leaves that reference out if the inner class never uses the outer object.) Make the nested class `static` if it doesn't need the outer object
- **Wrong `equals`/`hashCode`** on keys of a `HashMap`/`HashSet`: you add "the same" key again and again, and old entries can never be found or removed

```java
for (int i = 0; i < 1000; i++) {
    Screen s = new Screen();
    s.open();  // registers a listener in a static list
}              // 's' is gone, but each listener is still in the list
System.out.println(EventBus.listeners.size()); // 1000
```

For the leak and its fix (unregister in `close()`), see [this code](ListenerLeak.java).

## Cleaning Up Resources

- The GC frees **memory**, not other resources like files, sockets or database connections
- These must be closed explicitly, at a known point. Use **try-with-resources** (since Java 7) with any `AutoCloseable`:

```java
try (Connection c = new Connection("db")) {
    c.send("query");
} // close() runs here, even if an exception is thrown
```

For the full example, see [this code](CleanupDemo.java).

- **`finalize()`**: a method the GC might call before collecting an object. It is unreliable (it may run late or never) and slow. Deprecated in Java 9 and marked for removal in Java 18. Don't use it
- **`java.lang.ref.Cleaner`** (since Java 9): registers an action to run after an object becomes phantom reachable. Use it only as a safety net for when someone forgets to call `close()`, never as the main way to clean up

## Common Mistakes

- Thinking an object is collected as soon as it is eligible. It may happen much later, or never
- Calling `System.gc()` to "fix" memory problems. It's only a hint and usually makes things slower
- Believing Java can't leak memory. Anything still reachable stays, even if you'll never use it again
- Relying on the GC (or `finalize()`) to close files and connections. Use try-with-resources
- Expecting a `WeakReference` to be cleared while something else (even a `SoftReference`) still reaches the object
- Changing the collector or tuning flags without measuring first. Defaults are good for most programs
