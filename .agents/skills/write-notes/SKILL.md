---
name: write-notes
description: Write, expand, or revise a topic note (a README.md plus runnable example files) or its practice questions (QUESTIONS.md) in this learning repository. Use when the user asks to add notes on a topic, turn their rough notes or outline into a proper note, add examples to a note, fix or extend an existing note, or write interview questions, tricky questions or Q&A for a topic.
---

# Writing topic notes

These are the user's personal learning notes, and they will later be published on a public site. Two rules shape everything below:

1. **The user owns the content.** They decide what goes in and they write the key ideas in their own words. You structure, expand, add examples and verify. You do not replace their understanding with yours.
2. **Every claim must be correct.** Readers trust notes. A wrong note is worse than a missing one.

Before writing, read the language file for the note's language. It has the folder layout, the example-file conventions and how to compile and run code:

- Java: [languages/java.md](languages/java.md)

**Writing practice questions instead of a note?** Follow [questions.md](questions.md). It covers the `QUESTIONS.md` format, what makes a good tricky question, and how to verify every answer.

## Workflow

### 1. Get the user's input

- **If the user gave rough notes, bullets or an outline:** use them as the backbone. Keep their wording wherever it is correct and clear.
- **If the user gave only a topic name:** do not write the full note. Propose an outline (sections, the key points under each, and the planned example files) and stop for their approval or edits.
- **If you are editing an existing note:** read the whole README and its example files first. Make targeted changes and do not rewrite sections the user didn't ask about. If you spot an error elsewhere, report it (see step 5) rather than silently changing it.

### 2. Draft the note

Follow the note format below. Pick examples that show the one idea being taught, not clever code.

### 3. Write the example files

Write the example files following the language file. Every code block in the README that shows output must come from a real run.

### 4. Verify (required)

Run every check in the verification checklist below. If you can't compile or run code (for example, no toolchain installed), **stop and tell the user**. Do not present the note as finished, and do not invent output. The user can install the toolchain or explicitly accept an unverified draft. If they accept, put this comment at the top of the README: `<!-- UNVERIFIED: examples not executed -->`.

### 5. Report back

End with a short report:

- Files created or changed
- Verification result: compiled and ran X files, or why not
- **Needs your review:** any claim you aren't fully sure of, anything that depends on the language version, and any errors you noticed in existing notes but didn't change
- Any open questions

## Note format

Each topic is a folder holding a `README.md`, its example files and, optionally, a `QUESTIONS.md` (see [questions.md](questions.md)). Match the existing notes:

- `# Topic` as the H1, then `##` and `###` sections. No "Introduction" or "Conclusion" padding.
- Short bullet points over long paragraphs. Nested bullets for sub-points.
- Callouts as blockquotes: `> NOTE: ...` for key facts or gotchas.
- Link to example files with a relative link: `[example of creating strings](String1.java)` or `For example, see [this code](CylinderTest.java)`.
- Short inline code blocks for illustration, with the language tag, and output as end-of-line comments:

  ```java
  System.out.println(s1 == s2);      // false (different objects)
  System.out.println(s1.equals(s2)); // true (same content)
  ```

- Comparison tables when contrasting two or more concepts, with the aspect names in bold.
- Images live in the repo-root `images/` folder and are referenced with a root-absolute path: `![Alt text](/images/name.png)`. Never reference an image that doesn't exist. If a diagram would help, say so in the report rather than linking a missing file.
- Use bold sparingly, for the term being defined.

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
- [ ] Every example file was run, and every output comment in the file and the README matches the real output.
- [ ] Every snippet in the README is either taken from a verified example file or was checked with a scratch program.
- [ ] Every relative link (example files, images, other notes) points to a file that exists.
- [ ] No compiled artifacts or scratch files were left in the repo (build in the scratchpad or a temp directory).
- [ ] If a new topic folder was added, the repo-root `README.md` "Repository Structure" list was updated.
- [ ] Every uncertain or version-specific claim is listed in the report.
