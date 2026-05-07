# Scenario 2 — Support Tickets (Bounded Feature Work)

A Spring Boot application for managing support tickets with search and sorting. Existing behavior works; sorting and validation are missing. Your job is to add a bounded feature that touches several files and reflects a few small design choices.

**Task shape:** bounded feature work · multiple files · some design choices.
**Recommended model tier:** Balanced daily tier (Claude Sonnet, Codex, Gemini Pro).
**Time:** ~10 minutes.

## Prerequisites

- Java 25
- Gradle 9.4.1 (wrapper included)

## Setup

```bash
./gradlew build
./gradlew test
```

The current test suite has passing tests for existing behavior and failing tests for the missing sorting + validation behavior.

## Quick start

```bash
./gradlew bootRun
```

Open `http://localhost:8080` for the built-in ticket search UI (the easiest way to observe sorting behavior). Swagger UI is at `http://localhost:8080/swagger-ui.html`.

## API

```
GET /api/tickets
```

| Parameter   | Description                                                    |
|-------------|----------------------------------------------------------------|
| `query`     | Free-text search in title and description                      |
| `status`    | Filter by ticket status                                        |
| `sortBy`    | Sort field: `title`, `priority`, `assignee`, `createdAt`       |
| `direction` | Sort direction: `asc`, `desc`                                  |

Examples:
```bash
curl http://localhost:8080/api/tickets
curl "http://localhost:8080/api/tickets?status=open"
curl "http://localhost:8080/api/tickets?query=bug&sortBy=createdAt&direction=desc"
```

## Reproduce the missing behavior manually

Start the app: `./gradlew bootRun`. Open `http://localhost:8080` for the built-in ticket UI, or use `curl`.

```bash
# Works: sort by title or createdAt
curl "http://localhost:8080/api/tickets?sortBy=title&direction=asc"
curl "http://localhost:8080/api/tickets?sortBy=createdAt&direction=desc"

# Broken: sort by priority is silently ignored — order is the same as no sort
curl "http://localhost:8080/api/tickets?sortBy=priority&direction=desc"

# Broken: sort by assignee is silently ignored
curl "http://localhost:8080/api/tickets?sortBy=assignee&direction=asc"

# Broken: invalid sortBy is silently ignored — should return 400
curl -i "http://localhost:8080/api/tickets?sortBy=nonexistent"

# Broken: invalid direction is silently ignored — should return 400
curl -i "http://localhost:8080/api/tickets?sortBy=createdAt&direction=upward"
```

In the built-in UI at `http://localhost:8080`, change the **Sort by** dropdown to "priority" or "assignee" and observe that the order doesn't change. That's the gap.

## Run the operating loop

| Step | What to do here |
|------|-----------------|
| Task brief | 4-field brief. **Goal:** add sorting + parameter validation. **Context:** point at the failing tests, `TicketSearchEngine`, `TicketSearchCriteria`, and `TicketController`. **Constraints:** match existing patterns; don't introduce new abstractions; don't break existing search/filter behavior. **Done when:** all tests pass and the built-in UI sorts correctly. |
| Plan | Have the agent read the search engine, criteria, and controller, and propose a 3–6 step plan covering each affected file. |
| Execute | Approve the plan. Let the agent implement across the files in the plan — and only those files. |
| Verify | `./gradlew test` (must pass) plus a manual sort check via the built-in UI or a curl call. |
| Review | Diff per file. Are the changes consistent with the existing engine/criteria/controller patterns? |

## What to look for

- Did the agent enumerate all affected files in the plan, or guess them as it edited?
- Did sort direction handling and validation behave consistently across fields?
- Did anything outside the search/sort/validate path change?
- Did the agent verify with both `./gradlew test` and a real request?

## Project structure

```
src/main/java/com/workshop/supporttickets/
├── SupportTicketsApplication.java          Application entry point
├── model/
│   ├── Ticket.java                         Domain model
│   └── Priority.java                       Priority enum
├── data/
│   └── TicketDataStore.java                In-memory sample data
├── search/
│   ├── TicketSearchCriteria.java           Search/sort parameters
│   └── TicketSearchEngine.java             Filtering and sorting logic
├── service/
│   └── TicketService.java                  Service layer
└── controller/
    └── TicketController.java               REST endpoint
```
