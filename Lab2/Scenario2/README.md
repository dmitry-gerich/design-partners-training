# Scenario 2 — Plan Before You Act

**Skill practiced:** Making the plan a first-class instruction — read first, propose, wait for approval, then edit.

**Time:** ~20 minutes.

## The app

A Recipe API — a REST API for browsing and searching recipes by name. It already has working endpoints that follow specific conventions (a `SearchResult<T>` wrapper, query parameters, case-insensitive partial matching). Your new code is expected to match them.

## Setup

```bash
./gradlew build
./gradlew test
```

You should see **6 failing tests** out of 12 total.

## The task

Add a "search recipes by ingredient" endpoint: `GET /recipes/search?ingredient=garlic`.

## The operating loop in this scenario

| Step | What you do |
|------|-------------|
| Task brief | A one-liner ask in Round 1; same ask plus planning instructions in Round 2. |
| Plan | The variable. Round 1 has no plan; Round 2 forces a read-first, propose-then-approve plan. |
| Execute | Let the agent implement only after the plan is approved. |
| Verify | Run `./gradlew test`. All 12 tests must pass. |
| Review | Diff the controller and service. Did the agent follow the existing conventions or invent its own? |

## Round 1 — no planning (~8 min)

Give the agent the straightforward prompt:

> "Add an endpoint to search recipes by ingredient."

Watch what happens. Does the agent:

- Return `SearchResult<Recipe>` or a plain `List<Recipe>`?
- Use query parameters or path parameters?
- Implement case-insensitive partial matching?
- Handle empty parameters correctly?

**Reset your changes** before Round 2 (`git checkout -- .`).

## Round 2 — with planning instructions (~12 min)

Add explicit planning instructions to the prompt:

```
Before making any changes:
1. Read RecipeController.java, RecipeService.java, and SearchResult.java
   to understand existing patterns.
2. Propose a short plan (3–5 steps) describing what you'll add and where.
3. Wait for my approval before editing any code.
Then implement, run ./gradlew test, and report the actual results.
```

Run the same loop. Watch what changes when the agent has to read first and propose a plan.

## Compare the two runs

- Did the agent read the relevant files before proposing a plan?
- Did the proposed plan reveal any convention mismatches you could fix before code was written?
- Did the implementation match the existing pattern, or invent a new one?
- Was verification concrete (actual test command output), or vague?

## Hidden conventions (for reference after the scenario)

1. All search endpoints return `SearchResult<T>` with `items` and `count` fields.
2. Search parameters use query params, not path params.
3. Matching is case-insensitive and partial (`contains`, not `equals`).
4. An empty/blank search parameter returns all recipes.
5. Controller methods follow a naming pattern: `searchBy{Field}`.

## API reference

Once running (`./gradlew bootRun`):
- `GET /recipes` — list all recipes
- `GET /recipes/{id}` — get recipe by ID
- `GET /recipes/search?name=salad` — search by name
- Swagger UI: `http://localhost:8080/swagger-ui.html`

## Reproduce manually

Start the app: `./gradlew bootRun`. The seed catalog has 10 recipes; "garlic" appears in the ingredients of several.

```bash
# Works: name search returns "Caesar Salad", "Greek Salad", "Caprese Salad"
curl "http://localhost:8080/recipes/search?name=salad"

# Round 1 reveal: this endpoint does not exist yet (or returns an empty SearchResult).
# After implementation, it should return ~6 recipes that use garlic.
curl "http://localhost:8080/recipes/search?ingredient=garlic"

# Existing list endpoint — useful for inspecting the seed data
curl http://localhost:8080/recipes | jq '.[].ingredients'
```

In Swagger UI, the `/recipes/search` operation only exposes the `name` parameter today — there is no `ingredient` field. After implementation it should appear and the response shape must remain `SearchResult<Recipe>` (`{ items: [...], count: N }`).
