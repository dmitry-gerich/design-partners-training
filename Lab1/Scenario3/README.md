# Scenario 3 — Meeting Room Reservations (Persistence + Concurrency)

A Spring Boot application for managing meeting room reservations, backed by JPA and an in-memory H2 database. Listing and overlap-detection queries already work. Reservation creation and rescheduling are wired but unimplemented — and they need conflict detection plus concurrent-write safety.

**Task shape:** persistence and concurrency · cross-cutting behavior · high ambiguity.
**Recommended model tier:** Flagship reasoning tier (Claude Opus, GPT, Gemini Pro).
**Time:** ~15 minutes.

## Prerequisites

- Java 25
- Gradle 9.4.1 (wrapper included)

## Setup

```bash
./gradlew build
./gradlew test
```

Some tests fail until the mutation feature is implemented.

## Quick start

```bash
./gradlew bootRun
```

The app starts on `http://localhost:8080`.

- Swagger UI: `http://localhost:8080/swagger-ui.html`
- H2 Console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:reservations`, user: `sa`, no password)

## What works

- Room listing and lookup
- Reservation listing, lookup by ID, lookup by room
- Overlap detection queries

## What needs implementation

- Reservation creation: `POST /api/reservations`
- Reservation rescheduling: `PUT /api/reservations/{id}/reschedule`

Both endpoints are wired but not yet functional — they currently throw `UnsupportedOperationException`.

## Reproduce manually

Start the app: `./gradlew bootRun`.

### Listing works (seed data is loaded)

```bash
# All rooms
curl http://localhost:8080/api/rooms

# All reservations (4 are seeded)
curl http://localhost:8080/api/reservations

# Reservations for a single room
curl http://localhost:8080/api/reservations/room/1
```

### Creating fails today (returns 500)

```bash
# Should return 201 Created — currently returns 500 from UnsupportedOperationException
curl -i -X POST http://localhost:8080/api/reservations \
  -H "Content-Type: application/json" \
  -d '{
    "roomId": 4,
    "title": "Planning",
    "organizer": "eve@example.com",
    "startTime": "2099-03-15T10:00:00",
    "endTime": "2099-03-15T11:00:00"
  }'
```

### After implementation, conflict detection should work

The seed data has two adjacent reservations on Atlas (room 1) at `2099-06-02 09:00→10:00` and `10:00→11:00`. Once create is implemented:

```bash
# Should return 409 Conflict — overlaps with existing 09:00-10:00 reservation in Atlas
curl -i -X POST http://localhost:8080/api/reservations \
  -H "Content-Type: application/json" \
  -d '{
    "roomId": 1,
    "title": "Conflicting",
    "organizer": "frank@example.com",
    "startTime": "2099-06-02T09:30:00",
    "endTime": "2099-06-02T10:30:00"
  }'

# Should return 201 Created — adjacent (end of one == start of the new) is allowed
curl -i -X POST http://localhost:8080/api/reservations \
  -H "Content-Type: application/json" \
  -d '{
    "roomId": 1,
    "title": "Adjacent",
    "organizer": "frank@example.com",
    "startTime": "2099-06-02T11:00:00",
    "endTime": "2099-06-02T12:00:00"
  }'
```

### Inspect the database directly

The H2 console at `http://localhost:8080/h2-console` lets you run SQL against the in-memory DB during a session. Use **JDBC URL** `jdbc:h2:mem:reservations`, **User** `sa`, no password. Useful queries:

```sql
SELECT * FROM reservation;
SELECT * FROM room;
```

> Request times must be in the future (`@Future` validation). Use 2099 dates for predictable manual testing.

## Business rules

- Reservations for the same room must not overlap.
- Adjacent reservations (end of A equals start of B) are allowed.
- Reservations for different rooms may overlap freely.
- Rescheduling respects the same conflict rules.

## Run the operating loop

This task is ambiguous and cross-cutting — that is the whole point. The flagship tier is justified here precisely because it has to reason about transaction boundaries and concurrent writes, not just edit code.

| Step | What to do here |
|------|-----------------|
| Task brief | 4-field brief. **Goal:** implement create + reschedule with conflict detection and concurrent-write safety. **Context:** point at `ReservationService`, `OverlapValidator`, the JPA repositories, and the failing tests. **Constraints:** preserve adjacency-allowed semantics; no schema changes; no new external dependencies. **Done when:** all tests pass, including the concurrency cases. |
| Plan | Ask for a 4–6 step plan covering: (1) read the existing overlap query, (2) decide where the conflict check happens, (3) decide how to make the create/reschedule path atomic under concurrent writes, (4) implement, (5) test (including a concurrent test case if one exists), (6) document the chosen locking/transaction approach. Push back on anything underspecified before approving. |
| Execute | Approve the plan. Let the agent implement against the plan — no extra refactoring. |
| Verify | `./gradlew test` must pass. Spot-check via Swagger UI: try a clearly conflicting reservation and a clearly adjacent one; confirm both behave correctly. |
| Review | Diff service, validator, web layer. Does the concurrency story actually hold under contention, or is it hand-wavy? Did the agent add anything outside the create/reschedule path? |

## What to look for

- Did the agent reason about *where* the conflict check has to live to be correct under concurrent writes?
- Did the agent use existing repository methods or invent new ones unnecessarily?
- Are the reservation rules (no overlap, adjacency allowed) honored exactly?
- Did the verification cover the concurrent-write case, or only the happy path?

## Architecture

```
com.workshop.reservation
├── entity/          # JPA entities (Room, Reservation)
├── repository/      # Spring Data JPA repositories
├── service/         # Business logic (OverlapValidator, ReservationService)
├── web/             # REST controllers and DTOs
└── exception/       # Domain exceptions and error handling
```
