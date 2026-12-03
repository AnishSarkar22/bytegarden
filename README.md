# Bytegarden

Programming notes with real examples. Java is the first course. More languages will follow.

The site is for reading: it shows each example's code next to the output it really printed. You can't run code on the site. To try an example, copy it and run it on your own machine (see [Running an example](#running-an-example)).

The notes are MDX pages, and the repo is the site that publishes them. Every note also has a Markdown version at `/docs/<path>.mdx`, which the **Copy Markdown** and **Open** buttons at the top of each page use, for pasting into an AI chat or opening the source on GitHub. It's built with [Astro](https://astro.build) and [Fumadocs](https://fumadocs.dev).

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

## Contributing

Fixes and new notes are welcome. [CONTRIBUTING.md](CONTRIBUTING.md) covers how a note is laid out, how examples and their outputs work, and what to check before opening a pull request.

## License

[AGPL-3.0](LICENSE)
