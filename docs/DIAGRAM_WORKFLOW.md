# Diagram (UML/LLD) workflow for this repo

This repo is a Spring Boot (Java 11) + MongoDB journal app with a static HTML/JS UI. Use the workflow below to generate **UML** / **LLD** diagrams from *all files* and keep them in sync as the project evolves.

## 0) Recommended output format

Use **Mermaid** so diagrams render directly in GitHub/Markdown viewers.

- Put generated diagrams in `docs/diagrams/`
- Prefer `.md` files with fenced ` ```mermaid ` blocks

## 1) Create the “context bundle” (copy/paste input)

Run:

```powershell
./scripts/diagram-context.ps1
```

This generates `docs/diagram-context.md`. That file is the input you paste into your diagram-generation prompt.

## 2) Use the workflow prompt

Open `docs/DIAGRAM_WORKFLOW_PROMPT.md`, copy it into your LLM, and paste the full contents of `docs/diagram-context.md` where indicated.

## 3) Commit/check diagrams into the project

The prompt instructs the LLM to output files under `docs/diagrams/`. After you paste the output back into your repo:

```powershell
./mvnw -q test
```

## 4) Keeping diagrams correct

Whenever code changes (new endpoints, new DTO fields, repository changes, etc.):

1. Re-run `./scripts/diagram-context.ps1`
2. Re-run the workflow prompt
3. Replace only the affected diagram files in `docs/diagrams/`

