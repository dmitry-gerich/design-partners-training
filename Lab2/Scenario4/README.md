# Scenario 4 — From Prompt to Reusable Skill

**Skills practiced:** Spotting a winning prompt, capturing it as a small skill file, and reusing it on a sibling task.

**Time:** ~25 minutes.

## The app

A Task Tracker Service — a REST API for tasks that have a status (`TODO`, `IN_PROGRESS`, `DONE`, `BLOCKED`) and tags (e.g. `frontend`, `backend`, `infrastructure`).

## Setup

```bash
./gradlew build
./gradlew test
```

You should see **8 failing tests** out of 18 total.

## The two tasks

1. **Task 1:** Add "filter tasks by status" — `GET /tasks?status=TODO`
2. **Task 2:** Add "filter tasks by tag" — `GET /tasks?tag=frontend`

The two tasks are deliberately similar so a skill captured from Task 1 should make Task 2 noticeably faster.

## The operating loop in this scenario

| Step | What you do |
|------|-------------|
| Task brief | Round 1 uses everything from Scenarios 1–3 (brief + plan + project rules). Round 3 reuses your captured skill. |
| Plan | Both rounds plan first; the skill template makes the plan more consistent. |
| Execute | Implement each filter. |
| Verify | Run `./gradlew test` after each round. |
| Review | Compare time, scope, and convention adherence between Task 1 and Task 2. |

## Round 1 — Task 1, full toolkit (~10 min)

Apply everything from Scenarios 1–3:

- Write a 4-field task brief (Goal / Context / Constraints / Done-when).
- Include planning instructions (read first, propose, wait for approval).
- Lean on the existing `AGENTS.md` for guardrails.

Give the agent your prompt for Task 1. The 4 status-filter tests should pass.

## Round 2 — capture the skill (~5 min)

Look at the prompt that worked for Task 1. Boil it down to a small reusable template:

```markdown
## Skill: Add a filter to GET /tasks

Goal:        Add [FILTER_FIELD] filtering to GET /tasks via a "[PARAM_NAME]" query parameter.
Context:     Read TaskController.java and TaskService.java for existing filter patterns.
Constraints: Only modify TaskController.java and TaskService.java. Match existing patterns.
Plan:        1. Read existing filter code. 2. Add query param. 3. Add filter method. 4. Run tests.
Done when:   The [FILTER_FIELD] filter tests pass.
```

Save it where your team would actually find it (e.g. a `skills/` folder, a project rule file, or your prompt library).

## Round 3 — apply the skill to Task 2 (~10 min)

Instantiate the template for tag filtering:

```markdown
## Skill: Add a filter to GET /tasks

Goal:        Add tag filtering to GET /tasks via a "tag" query parameter.
Context:     Read TaskController.java and TaskService.java (including the status filter from Task 1).
Constraints: Only modify TaskController.java and TaskService.java. Match existing patterns.
Plan:        1. Read existing filter code. 2. Add tag query param. 3. Add tag filter method. 4. Run tests.
Done when:   The tag filter tests pass.
```

Does it work on the first try?

## Compare the runs

- How much faster was Task 2 with the skill template?
- What made the template reusable across both tasks?
- Could the same template work for other filters (priority, assignee)?
- Where would you store this skill so the next teammate finds it without asking?

## API reference

Once running (`./gradlew bootRun`):
- `GET /tasks` — list all tasks
- `GET /tasks/{id}` — get task by ID
- `GET /tasks?status=TODO` — filter by status (after Task 1)
- `GET /tasks?tag=frontend` — filter by tag (after Task 2)
- Swagger UI: `http://localhost:8080/swagger-ui.html`

## Reproduce manually

Start the app: `./gradlew bootRun`. The data store has 12 tasks across statuses (`TODO`, `IN_PROGRESS`, `DONE`, `BLOCKED`) and tags like `backend`, `frontend`, `infrastructure`, `documentation`.

```bash
# Works: list all 12 tasks
curl http://localhost:8080/tasks
curl http://localhost:8080/tasks/3

# Round 1 reveal (Task 1): status filter is not wired — returns all 12 instead of 5
curl "http://localhost:8080/tasks?status=TODO"

# Round 3 reveal (Task 2): tag filter is not wired — returns all 12 instead of 5
curl "http://localhost:8080/tasks?tag=backend"

# Once Task 1 is implemented, an unknown status should be rejected
curl -i "http://localhost:8080/tasks?status=CANCELLED"
```

In Swagger UI, the `GET /tasks` operation today does not advertise `status` or `tag` query parameters — that's the gap. After each task is implemented, the corresponding parameter should appear and filter correctly.

Expected counts after implementation:
- `status=TODO` → 5 tasks · `status=IN_PROGRESS` → 3 · `status=DONE` → 2 · `status=BLOCKED` → 2
- `tag=backend` → 5 · `tag=frontend` → 4 · `tag=infrastructure` → 4 (partial match: `infra`)
