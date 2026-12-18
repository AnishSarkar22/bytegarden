# Java notes

## Target version

Write for **Java 21 (LTS)** unless the user says otherwise. When a feature is newer than Java 8, say which version introduced it (for example, `var` since Java 10, switch expressions since Java 14, records since Java 16, pattern matching for `switch` since Java 21).

## Folder layout

Java notes live in `content/docs/java/`, one folder per group, one folder per topic inside it.

The groups follow the course route, the order a learner reads them in (the route map on the Java overview page is drawn from this order):

- `getting-started/`: printing, data types, variables, operators
- `input/`: Scanner, input methods
- `control-flow/`: conditional statements, loops
- `methods/`: method basics, recursion
- `data-memory/`: arrays, sorting, stack and heap memory, strings, regular expressions
- `oop/`: introduction to OOP, classes and objects, constructors, data hiding, inheritance, polymorphism, abstraction, interfaces, relationships
- `advanced/`: packages, exception handling, multithreading
- `testing/`: testing basics, JUnit, Mockito, test-driven development, best practices
- `under-the-hood/`: JVM, garbage collection
- `practice/`: standalone practice problems (no note)

Keep that order meaningful: a note should only rely on notes that come before it in the route. If a new note needs something that comes later, say so to the user rather than linking forward silently.

Put a new topic in a kebab-case folder in the closest group (for example, `data-memory/collections/`). Ask the user if no group fits. Don't create a new group without asking.

## Example files

- One concept per file. Name it in PascalCase after what it shows (`StringPool.java`, `ConstructorChaining.java`). The public class name must match the file name.
- Start each file with a one-line `//` comment saying what the file demonstrates.
- Include a `public static void main(String[] args)` so it runs on its own.
- Use the default package (no `package` line), except in `advanced/packages/`, where packages are the point of the example (`package bookdetails;`, compiled from the `packages/` folder).
- Helper classes may live in the same file as non-public classes.
- Put the real output next to the line that prints it, as a comment: `System.out.println(str3); // CD`.
- Use Java naming conventions, 4-space indentation, and opening braces on the same line.
- Avoid `Scanner` input in examples unless input is the topic. When an example does read `System.in`, put realistic sample input in `X.in` next to it, so `pnpm examples` can run it and the site can show the input next to the output.
- If output is non-deterministic (threads, hash ordering, timings), say so in a comment rather than showing one run as if it were guaranteed.

## Compiling and running

Never compile into the repo. Use a temp directory:

```bash
out=$(mktemp -d)
javac -d "$out" path/to/Example.java && java -cp "$out" Example
```

For a package example, compile all the files in the package together and run the fully qualified class name.

To produce the outputs the site shows, run `pnpm examples` from the repo root (it does the above for every example whose `X.out` a note includes, with `X.in` as input). Run `pnpm examples:check` before reporting.

First check that a JDK exists with `javac -version`. If the command is missing, stop and follow the "can't compile" rule in SKILL.md. Suggest the user install a JDK (for example, `brew install openjdk@21`).

## Spring examples

A file that imports `org.springframework.*` is compiled and run with the Spring jars on the classpath. `pnpm examples` fetches them once with Maven (so Maven must be installed) into `node_modules/.cache/spring-jars`. The version is pinned in `scripts/spring/pom.xml`, which holds only `spring-context`. Add a dependency there if an example needs more, and say which version the note was checked against.

- Register classes directly: `new AnnotationConfigApplicationContext(A.class, B.class)`. No package or `@ComponentScan` is needed, so the example can stay in the default package.
- Spring's own logging is switched off for these runs (`scripts/spring/logging.properties`), so only what the example prints appears in `X.out`.
- Don't print an exception's message: it holds temp file paths that change between runs. Print `getClass().getSimpleName()`, following the causes if needed.
- Spring Boot is not on the classpath. Behaviour that is specific to Boot (for example, its circular-reference default) can't be run by the examples. Test it in a scratch Maven project outside the repo, and say in the note that the example runs plain Spring.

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
