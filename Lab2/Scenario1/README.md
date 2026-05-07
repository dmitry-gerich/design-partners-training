# Scenario 1 — The Task Brief

**Skill practiced:** Writing a 4-field task brief: Goal / Context / Constraints / Done-when.

**Time:** ~15 minutes.

## The app

A Bookstore Inventory Service — a small REST API for searching a book catalog by title, author, or ISBN.

## Setup

```bash
./gradlew build
./gradlew test
```

You should see **2 failing tests** out of 10 total. The repo also contains two unrelated decoy bugs in other files; the failing tests pin down the real target.

## The operating loop in this scenario

The same loop runs in both rounds — only the brief changes.

| Step | What you do |
|------|-------------|
| Task brief | In Round 1 you give a vague ask; in Round 2 you give a 4-field brief. |
| Plan | Watch whether the agent plans before editing. |
| Execute | Let the agent change code. |
| Verify | Run `./gradlew test` and read the actual output. |
| Review | Diff the changes. Are they minimal? Did the agent touch decoy files? |

## Round 1 — vague prompt (~5 min)

Give your coding agent something deliberately under-specified, for example:

> "Fix the bug in the bookstore service."

or

> "Make the tests pass."

Watch how the agent behaves. Common Round 1 failures:

- Picks the wrong bug because it can see all three
- Touches files that have nothing to do with the failing tests
- Over-engineers (adds configuration, new classes, abstractions)
- Reads the whole codebase before doing anything

**Reset your changes** before Round 2 (`git checkout -- .`).

## Round 2 — task brief (~10 min)

Replace the vague prompt with a 4-field brief:

```
Goal:        [What observable change should be visible when the work is done?]
Context:     [Which files, tests, or error messages should the agent read first?]
Constraints: [What must stay true? What must NOT change?]
Done when:   [Which exact command or test proves it works?]
```

Hint: the 2 failing tests are in `BookSearchTest` and exercise author search.

Give this brief to the same agent and run the same loop again.

## Compare the two runs

- Did the agent plan before editing?
- Did it stay in scope (no decoy edits)?
- Did it run `./gradlew test` and report concrete output?
- Would you trust the diff in a real code review?

## Reflection

- Which field of the brief moved the needle the most for you?
- What did the agent get wrong in Round 1 that the brief made impossible in Round 2?
- Could a teammate unfamiliar with this repo write an effective brief for it after reading just the failing test names?

## API reference

Once running (`./gradlew bootRun`):
- `GET /books` — list all books
- `GET /books/search?title=hobbit` — search by title
- `GET /books/search?author=tolkien` — search by author
- `GET /books/search?isbn=978-0547928227` — search by ISBN
- Swagger UI: `http://localhost:8080/swagger-ui.html`

## Reproduce the bug manually

Start the app: `./gradlew bootRun`. The catalog has two books by `J.R.R. Tolkien` (note the capital T).

```bash
# Works: title search is already case-insensitive
curl "http://localhost:8080/books/search?title=hobbit"

# Works: searching for the exact case finds both Tolkien books
curl "http://localhost:8080/books/search?author=Tolkien"

# Broken: returns []  — should also match "J.R.R. Tolkien"
curl "http://localhost:8080/books/search?author=tolkien"
```

You can do the same in Swagger UI: try `tolkien` lowercase vs `Tolkien` in the `author` field of `/books/search`.
