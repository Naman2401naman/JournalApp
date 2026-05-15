# Workflow prompt: generate UML / LLD diagrams from this repo

You are a **software architect + LLD designer**. Your job is to generate accurate, code-faithful diagrams for the repository whose context is provided below.

## Rules (must follow)

1. **Do not hallucinate** classes, endpoints, fields, methods, packages, or database collections. Everything in diagrams must be grounded in the provided repository context.
2. If information is missing/ambiguous, **mark it explicitly** as `UNKNOWN` and propose a *short* list of clarifying questions at the end.
3. Prefer **Mermaid** diagrams in Markdown. Keep labels consistent with Java class names and file paths.
4. Reflect **both backend and frontend**:
   - Frontend: `src/main/resources/static/*` (UI + fetch calls)
   - Backend: Spring controllers/services/repositories/entities/DTOs/config
   - DB: MongoDB (collections inferred from `@Document(collection=...)` and repositories)
5. Ensure endpoints in diagrams match the code (paths, HTTP methods, query params, request/response DTOs, status codes where visible).

## Deliverables (write these files)

Create or update the following files exactly (content only; no extra commentary outside the files):

1. `docs/diagrams/01-architecture.md`
   - Mermaid `flowchart` diagram showing: Browser UI → Controllers → Services → Repositories → MongoDB
   - Include major configuration/auth (if any) as a side node.

2. `docs/diagrams/02-api.md`
   - A concise endpoint table (Markdown) listing each API route, method, query params, body DTO, response DTO, and which controller method handles it (by method name if present).

3. `docs/diagrams/03-domain-class-diagram.md`
   - Mermaid `classDiagram` covering:
     - Entities (`@Document`), enums, DTOs, repositories, services, controllers
     - Relationships (composition/aggregation/association) where evident
     - Key fields (only the important ones; don’t dump every getter/setter)

4. `docs/diagrams/04-sequence-diagrams.md`
   - Mermaid `sequenceDiagram` for these user stories:
     - Create user
     - Create journal entry
     - Filter/search journal entries (keyword/sentiment/category/favouriteOnly)
     - Dashboard summary load
   - Participants should include Browser (app.js), Controller, Service, Repository, MongoDB.

5. `docs/diagrams/05-data-model.md`
   - Explain MongoDB collections and documents in Markdown:
     - Collections and their document shape
     - References/links (e.g., `@DBRef`)
     - Indexes/uniqueness constraints

## Verification checklist (do this before final output)

Before writing files, verify:

- Every class you mention exists in context (package + name).
- Every endpoint path and HTTP method matches context.
- If a diagram includes a field type/enum value, confirm it exists.
- Keep diagrams readable (avoid 200-node diagrams; prefer focused diagrams that match deliverables above).

## Repository context (paste-in)

PASTE THE FULL CONTENTS OF `docs/diagram-context.md` BELOW THIS LINE.

