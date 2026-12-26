# Writing Style

The rules come from thinkcode.se. They apply to all prose in Vernal: the README, files under `docs/`, the explaining
text in the oaths, and text that Vernal shows to its users. Draft prose shown in the chat for approval is in scope,
since what governs is where the text ends up.

**Not in scope:** commit messages, code comments and the `.rules/` files.

**Where the kind of text matters:**

- In an oath, precision wins. The sentences and tables that steps match may repeat the same wording, and changing them
  is a test change that needs approval under `tdd.md`. The rules apply to the prose around them.
- ADRs follow the format in `adr.md`, in this voice.
- Anecdotes, questions as headings, `Conclusion`, `Resources` and `Acknowledgements` belong in longer texts. Leave them
  out of a README section or a message to the user.

## Line length

At most 120 characters per line, except tables, links and commands. Oaths have one sentence per line instead, see
`tdd.md`. Cause: a line break in the middle of a phrase hid it from Varar.

## Author voice from the pre-2026 archive

The thinkcode.se posts published before 2026 are the reference for the author's voice. These patterns recur across
tutorials, essays, and case studies. They are not permission to copy the archive's mistakes.

- Open with a concrete task, problem, conversation, annoyance, or reminder when there is one. Personal anecdotes are
  common, but do not invent one.
- Use `I` for experience and opinions, `we` for shared work, and `you` for instructions. Personal stance phrases such
  as `I think`, `I prefer`, and `from my perspective` are normal. Direct criticism is allowed, but qualify a
  recommendation when its context matters.
- Questions are part of the voice. Use them as titles, openers, headings, and transitions when they introduce a real
  issue and the post answers it. Do not add them as decoration.
- Prefer short-to-medium declarative sentences and paragraphs of roughly one to four sentences. Let technical
  explanations and essays run longer when needed; vary the rhythm instead of enforcing a word quota.
- Use natural contractions (`don't`, `doesn't`, `can't`, `it's`) and plain technical vocabulary. Expand an acronym on
  first use, commonly as `Term, ACRONYM`.
- Show concrete code, commands, file paths, or a running example, then explain the parts that matter. Use concrete,
  everyday comparisons and analogies. Dry, self-deprecating humor and occasional hyperbole fit the voice; abstract
  corporate imagery does not.
- Use descriptive, sentence-case headings based on a task, property, or question. Short posts can omit headings.
- Use bulleted lists for genuine properties, steps, and options. Domain enumerations and deliberate repetition for
  emphasis are allowed; the AI-structure rules below target decorative rhythm, not useful technical structure.
- A single short, labeled `Conclusion` is normal when it adds a practical recommendation or caveat. Do not add repeated
  verdict paragraphs after sections or a conclusion that merely restates the previous paragraph.
- Use `Resources` or `References` when the post has genuine references, and `Acknowledgements` or `Credits` when
  reviewers or collaborators helped. Resource entries use linked names and short descriptions, often with the author
  last. Name real reviewers and never invent references or acknowledgements.
- "Rough edges" means informal diction, asides, and direct opinions, not typos or grammatical errors. Correct mistakes;
  do not imitate the archive's `then`/`than`, `where`/`were`, duplicated-word, or agreement errors.

The AI-avoidance rules below are editorial filters for new prose, not claims that every older post follows them. Use
the archive for voice and structure, and do not treat its isolated wording or errors as instructions to imitate.

## Avoid AI-obvious punctuation

- No em dashes in prose. Use commas, periods, colons, or parentheses instead
- Go easy on semicolons in informal writing
- Colons before code listings and genuine lists are normal. Avoid stacking decorative colon-led blocks when a plain
  sentence would do
- Avoid generic one-word emphatic closers ("Good.", "Right.", "Exactly."). A rare, genuine sign-off such as "Done!"
  can fit the author's voice

## Banned words and phrases

- Never use: "delve", "dive into", "leverage", "craft", "elevate", "streamline"
- Never use: "landscape", "paradigm", "journey", "robust", "comprehensive", "seamless", "elegant", "powerful"
- Never use: "it's worth noting", "importantly", "notably", "genuinely"
- Never use: "game-changer", "cutting-edge", "state-of-the-art", "pave the way"
- Never use: "at its core", "the key takeaway is"
- Never use: "Let's dive in", "Let's explore", "Let's break this down"
- Never use: "Moreover", "Furthermore", "Additionally" as sentence openers
- Never use: "In today's", "In the modern", "In a world where", "In an era where" as openers
- Never use: "Whether you're a beginner or an expert" or similar audience-spanning constructions
- Never use: "Not only X, but also Y" or "It's not just X, it's Y" constructions
- Never use dramatic transitions: "All of a sudden", "Suddenly", "Just like that". Use "Now" or nothing
- Avoid starting sentences with "This is where..." or "That's where..."

## Avoid AI-obvious structure

- Vary paragraph rhythm. Not every paragraph should follow setup, contrast, punchline
- Do not default to decorative inline triplets ("fast, reliable, and maintainable"). Genuine bulleted lists, steps,
  and domain enumerations are fine
- Avoid decorative anaphoric triplets ("One X, one Y, and now Z"; "Not A. Not B. Just C."). Deliberate repetition for
  emphasis is allowed when it serves the argument
- Avoid mirrored sentence pairs ("X is not Y. X is Z.") when they are only rhetorical polish
- Avoid time- or scale-contrast punchlines ("took five minutes. could have taken days.") unless the comparison is the
  actual point
- Do not pair two metaphors against each other ("the X of A but the Y of B")
- Do not end every section with a grand summary paragraph. A single short, labeled `Conclusion` is normal when it adds
  a practical recommendation or caveat. Repeated verdict paragraphs that add nothing are the problem
- Reread test: if the last paragraph of a section just restates the one before it more pithily, cut it unless it is
  the post's single labeled `Conclusion` and adds something useful

## Tone

- Match the author's voice across the whole pre-2026 archive, using the positive conventions above rather than a few
  convenient posts
- Write like a practitioner talking to other practitioners, not like a keynote speaker
- Leave some rough edges in the form of informal diction, asides, and direct opinions. Correct typos and grammatical
  errors
- Say things once. Do not repeat the same point in different words unless deliberate emphasis or a short labeled
  `Conclusion` serves a purpose
- Avoid words that sound academic or editorial: "cognitively", "genuinely", "insidious", "calculus" (when used
  metaphorically), "value proposition"
- Use concrete, everyday comparisons and analogies. Avoid abstract corporate imagery ("more code to review" over
  "larger surface area")
- Make the point instead of announcing it. Delete or flatten sentences whose only job is to say the next one matters
  ("That is worth sitting with, because...", "and the reason is worth being precise about", "That shape is the
  story"). Plain connectives do the job: "and here is why", "That constraint explains..."
- Do not claim what the reader knows or has read ("Everyone has read about..."). Some readers have not
- Do not present a known constraint as a discovery ("the part I did not expect") when a seasoned developer would have
  seen it coming
- Blame accurately. A migration or a test upgrade *exposes* bugs, it does not create or cause them

## Mandatory tone check

For each new document or substantial edit, read 10 posts published before 2026, picked at random from the thinkcode.se
archive. Do it before writing, and compare again before presenting the result. A typo, a changed command or a single
reworded sentence does not need it.

```bash
curl -s https://www.thinkcode.se/sitemap.xml | grep -oE 'https://[^<]+/blog/20([01][0-9]|2[0-5])/[^<]+' | sort -R | head -10
```

Read the full prose of all 10, not only headings or excerpts, and draw a new sample each time. If the site can't be
reached, say that the check was skipped.

Compare sentence length and rhythm, paragraph density, first-person and direct-address voice, contractions, vocabulary,
questions, headings, use of lists and code, openings and closings, and level of polish. Fix anything that would look out
of place in the older posts. Do not copy their typos or grammatical errors.
