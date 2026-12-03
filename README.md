# Bytegarden

Programming notes with real examples. Java is the first course. More languages will follow.

The site is for reading: it shows each example's code next to the output it really printed. You can't run code on the site. To try an example, copy it and run it on your own machine (see [Running an example](#running-an-example)).

The notes are MDX pages, and the repo is the site that publishes them. It's built with [Astro](https://astro.build) and [Fumadocs](https://fumadocs.dev).

## Where things are

```
content/docs/
└── java/
    ├── meta.json                 course title, icon, order of groups
    ├── index.mdx                 course overview
    └── getting-started/          one folder per group
        ├── meta.json             group title and page order
        └── operators/            one folder per topic
            ├── index.mdx         the note
            ├── Swap.java ...     its examples
            └── Swap.in / .out    sample input, and the output saved by `pnpm examples`
public/images/java/               images used in the notes
src/                              site code (layout, widgets, search)
```

Groups in the Java course, in route order: `getting-started`, `input`, `control-flow`, `methods`, `data-memory`, `oop`, `advanced`, `under-the-hood`, plus `practice` for standalone problems. The route map on the course overview page is drawn from this order (the `meta.json` files), so it updates itself when you add a note.

## Running an example

Each example runs on its own from its topic folder:

```bash
cd content/docs/java/getting-started/operators
java Swap.java
```

## Running the site

This project uses **pnpm** (npm is blocked).

| Command               | What it does                                                         |
| :-------------------- | :------------------------------------------------------------------- |
| `pnpm install`        | Install dependencies                                                 |
| `pnpm dev`            | Dev server at `localhost:4321`                                       |
| `pnpm build`          | Build the static site into `dist/`                                   |
| `pnpm preview`        | Serve the built site locally                                         |
| `pnpm examples`       | Run the Java examples (needs a JDK) and save their outputs as `.out` |
| `pnpm examples:check` | Check every example compiles, is shown, and has a current output     |

## Writing a note

- Add a topic folder with an `index.mdx` in the right group, and add the folder name to that group's `meta.json`.
- Frontmatter holds the `title`, an optional `description`, and an `icon` (a [Hugeicons](https://hugeicons.com/icons) name like `VariableIcon`). Only topic pages get an icon. A group has no `index.mdx` of its own (an introduction is a topic listed first, like `oop/introduction/`), so group labels in the sidebar stay plain.
- Show each example file as code tabs: its code, its input (`Swap.in`, if it reads `System.in`) and its output:

  ```mdx
  <include meta='tab="Swap.java"'>./Swap.java</include>

  <include lang="text" meta='tab="Input"'>./Swap.in</include>

  <include lang="text" meta='tab="Output"'>./Swap.out</include>
  ```

  Related examples share one set of tabs, a tab per file with its output under the code. See the write-notes skill (`.agents/skills/write-notes/SKILL.md`) for the details.
- Output files are generated, never written by hand: `pnpm examples` compiles and runs every example a note shows the output of (needs a JDK) and saves `X.out`. `pnpm examples:check` fails if an output is out of date, an example doesn't compile, or a `.java` file isn't on the site. GitHub runs the check on every push.
- The repo is private: never link to GitHub or to a `.java` file. Show examples with `<include>` instead.
- Use `<Callout>` for key facts. Interactive widgets live in `src/components/widgets/` and are registered in `src/components/mdx.tsx`.
- In MDX, a `<` or `{` outside code starts a component or expression, so put symbols and generics in backticks.
