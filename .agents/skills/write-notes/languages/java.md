# Java notes

## Target version

Write for **Java 21 (LTS)** unless the user says otherwise. When a feature is newer than Java 8, say which version introduced it (for example, `var` since Java 10, switch expressions since Java 14, records since Java 16, pattern matching for `switch` since Java 21).

## Folder layout

Topics are grouped by area at the repo root:

- `core-concepts/`: JVM, memory (stack and heap), data types, variables, operators, strings
- `input-output/`: printing, input methods, Scanner
- `control-flow/`: conditional statements, loops
- `data-structures/`: arrays, collections, sorting
- `oops/`: classes and objects, constructors, inheritance, polymorphism, abstraction, interfaces, relationships, data hiding
- `advanced-topics/`: multithreading, exception handling, garbage collection
- `Methods/`, `recursion/`, `regular-expressions/`, `packageManagement/`

Put a new topic in a kebab-case subfolder of the closest area (for example, `data-structures/collections/`). Ask the user if no area fits. Don't create a new top-level area without asking.

## Example files

- One concept per file. Name it in PascalCase after what it shows (`StringPool.java`, `ConstructorChaining.java`). The public class name must match the file name.
- Start each file with a one-line `//` comment saying what the file demonstrates.
- Include a `public static void main(String[] args)` so it runs on its own.
- Use the default package (no `package` line), except under `packageManagement/`, where packages are the point of the example.
- Helper classes may live in the same file as non-public classes.
- Put the real output next to the line that prints it, as a comment: `System.out.println(str3); // CD`.
- Use Java naming conventions, 4-space indentation, and opening braces on the same line.
- Avoid `Scanner` input in examples unless input is the topic. Examples should run without user interaction, so their output is deterministic and can be checked.
- If output is non-deterministic (threads, hash ordering, timings), say so in a comment rather than showing one run as if it were guaranteed.

## Compiling and running

Never compile into the repo. Use a temp directory:

```bash
out=$(mktemp -d)
javac -d "$out" path/to/Example.java && java -cp "$out" Example
```

For a package example, compile all the files in the package together and run the fully qualified class name.

First check that a JDK exists with `javac -version`. If the command is missing, stop and follow the "can't compile" rule in SKILL.md. Suggest the user install a JDK (for example, `brew install openjdk@21`).

## Known traps

Agents often get these wrong. Check them carefully if a note touches them:

- **`hashCode()`** is *not* "the memory address". The default implementation is unspecified, and objects can move in memory. Only the equals/hashCode contract is guaranteed.
- **Java is always pass-by-value.** For objects, the value passed is the reference.
- **`Integer` caching:** `Integer.valueOf` (and autoboxing) caches -128 to 127. `==` on boxed values outside that range is usually `false`. Never recommend `==` on wrapper types.
- **String pool:** literals and compile-time constant expressions are interned. Strings built at runtime (concatenation with variables, `new String`) are not, unless `intern()` is called. The string pool has lived on the heap since Java 7.
- **`new String("Java")`** creates at most one *new* object at runtime. The literal's pooled object comes from resolving the literal (in HotSpot, lazily, the first time that line runs), not from the `new` expression itself.
- **Default constructor:** the compiler adds one only when the class declares no constructors. Fields get default values whether or not a constructor exists.
- **Default values** apply to fields and array elements, *not* local variables, which must be assigned before use.
- **`static` methods can't be overridden.** They are hidden. Private methods aren't overridden either.
- **Interfaces** can have `default`, `static` (since 8) and `private` (since 9) methods. Interface fields are always `public static final`.
- **Checked vs unchecked exceptions:** `RuntimeException` and `Error` and their subclasses are unchecked. `finally` normally runs, but not if the JVM exits (`System.exit`) or the thread is killed.
- **Integer overflow** wraps silently. Integer division truncates toward zero, and `%` takes the sign of the dividend.
- **`char` arithmetic:** `'a' + 1` is an `int`.
- **Threads:** `volatile` gives visibility, not atomicity. `count++` is not atomic. Don't claim any thread interleaving order is guaranteed.
- **Synchronous vs asynchronous message passing:** asynchronous means the sender does *not* wait. Double-check definitions that come in contrasting pairs, because copy-paste errors are common.
