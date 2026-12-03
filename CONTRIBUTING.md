# Contributing to Bytegarden

Thanks for helping. Fixes to existing notes (typos, wrong facts, unclear explanations) and new notes are both welcome. For a new topic or a big rewrite, open an issue first so we can agree on where it fits in the course.

## Setup

- **Node** 22.23.4 or later and **pnpm** (`npm` is blocked by the project config)
- A **JDK** (21 or later) if you add or change Java examples

```bash
pnpm install
pnpm dev        # site at localhost:4321
```

See the [README](README.md) for where things are and the other commands.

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
- Show examples with `<include>`, never by linking to a `.java` file: a relative link 404s on the site.
- Use `<Callout>` for key facts. Interactive widgets live in `src/components/widgets/` and are registered in `src/components/mdx.tsx`.
- In MDX, a `<` or `{` outside code starts a component or expression, so put symbols and generics in backticks.

## Example outputs

Output files are generated, never written by hand. The site shows what each example really printed, so after adding or changing an example:

```bash
pnpm examples         # compile and run the examples, save their output as X.out
```

Commit the `.java` file together with its `.out` (and `.in`, if it reads input).

## Before opening a pull request

```bash
pnpm examples:check   # every example compiles, is shown by a note, and has a current output
pnpm typecheck        # only needed if you changed site code in src/
```

GitHub runs both on every pull request. Check the page in `pnpm dev` too: the tabs, callouts and links should look right.

Keep a pull request to one topic or one fix, and write the commit message as what the change does ("Explain static blocks", not "update notes").

## License

By contributing, you agree that your contributions are licensed under the project's [AGPL-3.0](LICENSE) license.
