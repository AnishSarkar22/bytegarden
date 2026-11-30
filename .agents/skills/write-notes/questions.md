# Writing practice questions

Each topic can have a `questions.mdx` page in its folder, next to its `index.mdx`. It shows in the sidebar under the topic, at `/docs/<language>/<group>/<topic>/questions`. It holds interview-style questions with full answers. It has two jobs:

1. **Interview practice:** questions that are actually asked, especially the tricky ones where the obvious answer is wrong.
2. **Deep understanding:** every answer explains *why* and *how*, not just *what*.

The accuracy rules in [SKILL.md](SKILL.md) apply in full. A wrong answer in a question file does more harm than a wrong line in a note, because readers memorise it.

## Workflow

1. **Read the topic first.** Read the topic's `index.mdx`, its example files, and the language file's "Known traps". If the topic has no note yet, stop and offer to write the note first.
2. **Use the user's input.** If the user gave their own questions or guesses at answers, use them as the backbone. Keep their wording where it is correct, and correct their answers where they're wrong, explaining why.
3. **Write the questions** following the format and mix below.
4. **Verify every answer** (see [Verification](#verification)).
5. **Link from the note.** Add one line at the end of the topic's `index.mdx`: `Practice: [interview questions on <topic>](/docs/<language>/<group>/<topic>/questions)`. Adding `questions.mdx` turns the topic into an expandable sidebar entry, so no `meta.json` change is needed.
6. **Report back** as in SKILL.md, plus any **gaps**: questions whose answer needs something the note doesn't cover yet. List them as suggested additions to the note. Don't edit the note's content without asking.

When editing an existing `questions.mdx`, read it all first, add or fix only what was asked, and keep the numbering continuous.

## What makes a good question

Aim for 10 to 15 questions per topic, ordered from basic to tricky. Depth beats count.

Mix these kinds. At least half of the questions should need reasoning or code tracing, not recall:

| Kind               | Example                                                                  |
| ------------------ | ------------------------------------------------------------------------ |
| **Predict output** | "What does this print?" with a short snippet                             |
| **Count**          | "How many objects are eligible for GC after line 5?"                     |
| **Compiles?**      | "Does this compile? If not, why?"                                        |
| **Trap**           | A case where the obvious answer is wrong (`==` on strings, `Integer` cache) |
| **Why**            | "Why are strings immutable?", "Why must `wait()` be called in a loop?"   |
| **Compare**        | "Abstract class or interface: when would you pick each?"                 |
| **Spot the bug**   | "This code leaks memory / deadlocks / loses updates. Find out why."      |
| **What if**        | "What changes if this field is made `static`?"                           |

- Prefer questions that make the reader **trace** what happens over ones that test definitions.
- Each trap should teach the **rule** behind it, so the reader can handle variations they haven't seen.
- Combine ideas from this topic with earlier topics where it's natural (for example, references from the memory note inside a GC question).

Avoid:

- Trivia (who created it, release dates) unless the version actually changes the behaviour.
- Questions whose only answer is "it depends on the JVM", unless knowing *what* is not guaranteed is the point of the question.
- Trick questions that rely on typos, unreadable code or misleading formatting. Tricky should mean "tests a real misunderstanding", not "hard to read".
- Popular interview questions that are built on folklore. If a common question has a wrong "standard answer", include it and explain why the standard answer is wrong.

## Format

````mdx
---
title: "<Topic>: Practice Questions"
icon: HelpCircleIcon
---

Answers are hidden. Try each question before opening its answer.

## Q1. <Short title> `Basic`

<The question. Code if needed:>

```java
Box a = new Box();
Box b = a;
a = null;
```

Is the `Box` object eligible for garbage collection?

<details>
<summary>Answer</summary>

**No.** `b` still refers to it.

**Why:** <how it works: the rule, the mechanism, step by step if it helps>

**Remember:** <one-line takeaway or the trap to watch for> (optional)

Read more: [Reachability](/docs/java/under-the-hood/garbage-collection#reachability)

</details>
````

- Difficulty tag after the title: `Basic`, `Medium` or `Tricky`.
- Keep a blank line after `<summary>...</summary>` and before `</details>`, or the markdown inside won't render. The MDX gotchas in SKILL.md apply here too.
- **Short answer first, in bold.** Then the explanation. Then a link to the section of the note that covers it.
- For output questions, show the exact output in a `text` block inside the answer.
- For "doesn't compile" answers, say which line fails and why, in plain words. Don't paste the full compiler message.
- Snippets: as short as possible while still complete enough to be unambiguous. If the snippet is a fragment, say what's around it ("inside `main`", "assume `Box` has a `String name` field").
- Number questions continuously (`Q1`, `Q2`, ...) so they can be referred to.

## Verification

Before reporting, for every question:

- [ ] Every snippet was compiled and run in a scratch program (in the scratchpad or a temp directory, never in the repo). Output answers match the real output exactly.
- [ ] Every "doesn't compile" answer was confirmed by actually compiling it.
- [ ] Every snippet whose behaviour is non-deterministic (threads, GC, hash ordering) is asked as a question about what is **guaranteed**, never as "what does this print".
- [ ] Every factual claim in an explanation is either checked with a test program or listed under "Needs your review".
- [ ] Every "Read more" link points to a heading that exists in the note.
- [ ] `pnpm build` passes.
