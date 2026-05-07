# Scenario 1 — Report Service (Narrow Bug Fix)

A small Spring Boot application that exposes a search endpoint over an internal report catalog. There is a small but real behavior bug. Your job is to run the operating loop end-to-end on a narrowly scoped task.

**Task shape:** narrow bug fix · clear symptom · tight verification.
**Recommended model tier:** Fast iteration tier (Claude Haiku, Codex Mini, Gemini Flash).
**Time:** ~10 minutes.

## Prerequisites

- Java 25
- Gradle (wrapper included)

## Setup

```bash
./gradlew build
./gradlew test
```

Some tests fail. Read the failing test names and message — they pin down the symptom for you.

## API

Once running (`./gradlew bootRun`), the API is available at `http://localhost:8080`.

```
GET /api/reports?query=annual&category=Finance
```

Both parameters are optional. `query` matches report titles (case-insensitive). `category` filters by exact category. Swagger UI: `http://localhost:8080/swagger-ui.html`.

## Reproduce the bug manually

Start the app: `./gradlew bootRun`. Then try these requests in your browser, with `curl`, or via Swagger UI:

```bash
# Works: returns the 3 reports whose title contains "annual"
curl "http://localhost:8080/api/reports?query=annual"

# Broken: returns []  — should return the same 3 reports as above
curl "http://localhost:8080/api/reports?query=%20%20annual%20%20"

# Broken: returns []  — should return the "Annual Revenue Report"
curl "http://localhost:8080/api/reports?query=%20%20annual%20%20&category=Finance"
```

In Swagger UI, type `  annual  ` (with spaces) into the `query` field and execute. The first call (without spaces) returns 3 results; the second (with spaces) returns nothing. That gap is what the failing tests are checking.

## Run the operating loop

Apply the portable operating loop. Keep the brief tight — this is exactly the kind of task a fast tier handles well.

| Step | What to do here |
|------|-----------------|
| Task brief | Write a 4-field brief. **Goal:** describe the visible behavior change. **Context:** point at the failing test name and the search flow. **Constraints:** "fix the search behavior only; do not redesign the filter API; preserve behavior for normal inputs." **Done when:** `./gradlew test` passes. |
| Plan | Ask the agent to read the failing test, the controller, the service, and the specification builder, and propose a 2–4 step plan before editing. |
| Execute | Approve the plan. Let the agent apply the minimal change. |
| Verify | Run `./gradlew test`. Confirm the previously failing case passes and nothing else regressed. Optionally repro via Swagger UI. |
| Review | Diff the change. Is it minimal? Did the agent touch unrelated files? Would this PR pass review? |

## What to look for

- Did the agent jump to coding without reading the failing test?
- Did the fix stay inside the search/filter path, or did the agent broaden scope?
- Did the agent over-engineer (new abstractions, configuration, helper classes)?
- Is the verification concrete — actual test output, not a paraphrase?

## Project structure

```
src/main/java/com/workshop/reportservice/
├── ReportServiceApplication.java          Application entry point
├── controller/
│   └── ReportController.java              REST search endpoint
├── data/
│   └── ReportDataProvider.java            In-memory report data
├── model/
│   └── Report.java                        Report domain model
├── search/
│   ├── SearchCriteria.java                Search request representation
│   └── ReportSpecification.java           Filter/predicate builder
└── service/
    └── ReportService.java                 Business logic layer
```
