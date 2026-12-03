---
name: write-notes
description: Write, expand, or revise a topic note (an index.mdx page plus example files shown as code tabs) or its practice questions (questions.mdx) in this learning repository, which is also the Bytegarden site (Astro + Fumadocs). Use when the user asks to add notes on a topic, turn their rough notes or outline into a proper note, add examples to a note, fix or extend an existing note, or write interview questions, tricky questions or Q&A for a topic.
---

# Writing topic notes

These are the user's personal learning notes, published as the Bytegarden site. The repo *is* the site: every note is an MDX page under `content/docs/`. Two rules shape everything below:

1. **The user owns the content.** They decide what goes in and they write the key ideas in their own words. You structure, expand, add examples and verify. You do not replace their understanding with yours.
2. **Every claim must be correct.** Readers trust notes. A wrong note is worse than a missing one.

Before writing, read the language file for the note's language. It has the folder layout, the example-file conventions and how to compile and run code:

- Java: [languages/java.md](languages/java.md)

**Writing practice questions instead of a note?** Follow [questions.md](questions.md). It covers the `questions.mdx` format, what makes a good tricky question, and how to verify every answer.

## Workflow

### 1. Get the user's input

- **If the user gave rough notes, bullets or an outline:** use them as the backbone. Keep their wording wherever it is correct and clear.
- **If the user gave only a topic name:** do not write the full note. Propose an outline (sections, the key points under each, and the planned example files) and stop for their approval or edits.
- **If you are editing an existing note:** read the whole `index.mdx` and its example files first. Make targeted changes and do not rewrite sections the user didn't ask about. If you spot an error elsewhere, report it (see step 5) rather than silently changing it.

### 2. Draft the note

Follow the note format below. Pick examples that show the one idea being taught, not clever code.

### 3. Write the example files

Write the example files following the language file. Every code block in the note that shows output must come from a real run.

### 4. Verify (required)

Run every check in the verification checklist below. If you can't compile or run code (for example, no toolchain installed), **stop and tell the user**. Do not present the note as finished, and do not invent output. The user can install the toolchain or explicitly accept an unverified draft. If they accept, put this MDX comment right after the frontmatter: `{/* UNVERIFIED: examples not executed */}`.

### 5. Report back

End with a short report:

- Files created or changed
- Verification result: compiled and ran X files, or why not
- **Needs your review:** any claim you aren't fully sure of, anything that depends on the language version, and any errors you noticed in existing notes but didn't change
- Any open questions

## Note format

Each topic is a folder `content/docs/<language>/<group>/<topic>/` holding:

- `index.mdx`: the note. Its URL is `/docs/<language>/<group>/<topic>`.
- The topic's example files, next to it.
- Optionally `questions.mdx` (see [questions.md](questions.md)).

The language file lists the groups. A group folder has a `meta.json` whose `pages` array sets the sidebar order. **Add every new topic's folder name to it**, or the page won't appear in the sidebar. A group has no `index.mdx` of its own: clicking a group in the sidebar only opens it. An introduction to a group is a topic like any other, listed first (like `oop/introduction/`).

Match the existing notes:

- Frontmatter instead of an H1. The page renders the title itself, so don't add a `#` heading:

  ```mdx
  ---
  title: Operators and Expressions
  description: Precedence, bitwise operators and type conversion.
  icon: BinaryCodeIcon
  ---
  ```

  `description` is optional. `icon` is a Hugeicons export name from the free set (https://hugeicons.com/icons, for example `VariableIcon`). A misspelt icon name fails the build. Give every topic page an icon. Groups have no page, so their sidebar labels stay icon-free.
- `##` and `###` sections. No "Introduction" or "Conclusion" padding.
- Short bullet points over long paragraphs. Nested bullets for sub-points.
- Callouts use the Fumadocs component, not blockquotes: `<Callout>...</Callout>` for key facts or gotchas, `<Callout title="Rule">` for a rule, `<Callout type="warn">` for a common mistake.
- **Examples:** never link to a `.java` file (a relative link 404s on the site), and don't add GitHub links to examples: each page already has an **Open in GitHub** button. Show every example file in the note as code tabs, pulling the file in with `<include>`, where the example is relevant. The site doesn't run code: it shows the code, and the output the example really printed, saved next to it as `X.out` by `pnpm examples`.

  One example: tabs for its code, its input (if it reads `System.in`) and its output.

  ```mdx
  <include meta='tab="Swap.java"'>./Swap.java</include>

  <include lang="text" meta='tab="Input"'>./Swap.in</include>

  <include lang="text" meta='tab="Output"'>./Swap.out</include>
  ```

  Several related examples (variations on one idea): list what each file shows first, then one tab per file, holding its code with its input and output under it. The site labels the blocks under the code "Input" and "Output":

  ```mdx
  - `Pattern1.java`: ...
  - `Pattern2.java`: ...

  <include meta='tab="Pattern1.java"'>./Pattern1.java</include>

  <include lang="text" meta='tab="Pattern1.java"'>./Pattern1.out</include>

  <include meta='tab="Pattern2.java"'>./Pattern2.java</include>

  <include lang="text" meta='tab="Pattern2.java"'>./Pattern2.out</include>
  ```

  A program split over several files (a package example): one tab per file, then one Output tab. Prefer one file with several classes (only one `public`) when splitting isn't the point of the example.

  Tabs group with the code blocks right next to them, so put text between two separate examples, or they merge into one set of tabs. Inside a list item, indent the `<include>` lines with the item.

  In the text, refer to an example by file name: ``see this code (`Swap.java`, below)``. Files next to `X.java`:
  - `X.in`: what it reads from `System.in`. Write realistic input, so the program runs as shown.
  - `X.args`: its command-line arguments, space-separated.
  - `X.out`: its output. **Never write it by hand.** After adding or changing an example, run `pnpm examples`, which compiles and runs every example whose output a note shows (with its `.in` and `.args`) on a real JDK and saves the output. `pnpm examples:check` changes nothing and fails if any output is out of date, any example doesn't compile, or any `.java` file isn't shown by a note. GitHub runs it on every push.

  Leave out the Output tab (show only the code) when the output isn't the same on every run (threads, timings, hash ordering, garbage collection), when the program never ends (a deadlock demo), when it has no `main`, or when the output is huge (a `StackOverflowError` trace). Say in the text what to look for instead.
- Link to other notes by site URL, with an anchor if needed: `[Stack and Heap Memory](/docs/java/data-memory/memory)`.
- Short inline code blocks for illustration, with the language tag, and output as end-of-line comments:

  ```java
  System.out.println(s1 == s2);      // false (different objects)
  System.out.println(s1.equals(s2)); // true (same content)
  ```

- Comparison tables when contrasting two or more concepts, with the aspect names in bold.
- Images live in `public/images/<language>/` and are referenced with a root-absolute path: `![Alt text](/images/java/name.png)`. Never reference an image that doesn't exist. If a diagram would help, say so in the report rather than linking a missing file.
- Use bold sparingly, for the term being defined.
- **MDX gotchas:** outside code, a `<` starts a component and `{` starts an expression. Put symbols like `<`, `<<`, `{}` and generics like `List<String>` in inline code, or escape them as `\<` and `\{`. HTML comments (`<!-- -->`) are invalid. Use `{/* */}`.
- Interactive widgets (like `<BitPlayground />` in the operators note) are React components in `src/components/widgets/`, registered in `src/components/mdx.tsx`. Only use ones that exist.

### Content rules

- Define a term before using it. Order sections from basic to advanced.
- Cover the common mistakes and gotchas for the topic. That is where notes earn their value.
- Don't pad. Leave out history, trivia and "in this section we will learn".
- No content copied from external sources. Explain in plain words.

## Accuracy rules

- **Never write output you haven't observed.** Every `// output` comment and every "prints X" must match an actual run.
- **Be precise about what the specification guarantees versus what one implementation does.** Say "typically", "in HotSpot" or "not guaranteed" where that is the truth. Don't present implementation details as language rules.
- **State version-dependent behaviour** (for example, "since Java 14"). The language file gives the target version.
- **If you aren't sure, don't guess.** Either check it by writing and running a small test program, or list it under "Needs your review". Treat confident-sounding folklore with suspicion. The language file lists known traps.
- Don't "fix" the user's wording into something less accurate for the sake of style.

## Verification checklist

Run through this before reporting:

- [ ] Every example file compiles with no errors.
- [ ] Every example file was run, and every output comment in the file and the note matches the real output.
- [ ] Every snippet in the note is either taken from a verified example file or was checked with a scratch program.
- [ ] Every link (images, other notes) points to a file or page that exists, and nothing links to GitHub or to a `.java` file.
- [ ] Every example file in the topic folder is shown in the note with `<include>` code tabs, and `pnpm examples` was run after adding or changing one. `pnpm examples:check` passes.
- [ ] No compiled artifacts or scratch files were left in the repo (build in the scratchpad or a temp directory).
- [ ] If a new topic folder was added, it is listed in its group's `meta.json`.
- [ ] `pnpm build` passes (it catches MDX syntax errors, bad icon names and broken components).
- [ ] Every uncertain or version-specific claim is listed in the report.
