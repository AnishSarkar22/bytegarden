# Bytegarden

Programming notes you can read, run and play with. Java is the first course. More languages will follow.

The notes are MDX pages, and the repo is the site that publishes them. It's built with [Astro](https://astro.build) and [Fumadocs](https://fumadocs.dev).

## Where things are

```
content/docs/
└── java/
    ├── meta.json                 course title, icon, order of groups
    ├── index.mdx                 course overview
    └── basics/                   one folder per group
        ├── meta.json             group title and page order
        └── operators/            one folder per topic
            ├── index.mdx         the note
            └── Swap.java ...     its runnable examples
public/images/java/               images used in the notes
src/                              site code (layout, widgets, search)
```

Groups in the Java course: `basics`, `input-output`, `control-flow`, `methods`, `data-structures`, `oop`, `under-the-hood`, `advanced`, plus `practice` for standalone problems.

## Running an example

Each example runs on its own from its topic folder:

```bash
cd content/docs/java/basics/operators
java Swap.java
```

## Running the site

This project uses **pnpm** (npm is blocked).

| Command        | What it does                         |
| :------------- | :----------------------------------- |
| `pnpm install` | Install dependencies                 |
| `pnpm dev`     | Dev server at `localhost:4321`       |
| `pnpm build`   | Build the static site into `dist/`   |
| `pnpm preview` | Serve the built site locally         |

## Writing a note

- Add a topic folder with an `index.mdx` in the right group, and add the folder name to that group's `meta.json`.
- Frontmatter holds the `title`, an optional `description`, and an `icon` (a [Hugeicons](https://hugeicons.com/icons) name like `VariableIcon`). Only topic pages get an icon; a group's own `index.mdx` has none, so group labels in the sidebar stay plain.
- Let readers run an example in the browser with the Java playground (CheerpJ, Java 21). Import the file next to the note and pass it in:

  ```mdx
  import swap from './Swap.java?raw';

  <JavaPlayground code={swap} />
  ```

  Readers can copy, edit and rerun it. If the program reads `System.in`, an Input box appears, and `stdin="..."` pre-fills it. `args="..."` passes command-line arguments. For programs that can't run in a browser (they never end, or depend on real-JVM behaviour), use `runnable={false} note="why"` to show the code only.
- The repo is private: never link to GitHub or to a `.java` file. Show examples with the playground instead.
- Use `<Callout>` for key facts. Interactive widgets live in `src/components/widgets/` and are registered in `src/components/mdx.tsx`.
- In MDX, a `<` or `{` outside code starts a component or expression, so put symbols and generics in backticks.
