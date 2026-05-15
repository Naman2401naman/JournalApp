# Sequence diagrams (LLD)

## Create user

```mermaid
sequenceDiagram
  participant UI as Browser (app.js)
  participant UC as UserController
  participant US as UserService
  participant UR as UserRepository
  participant DB as MongoDB

  UI->>UC: POST /api/users (CreateUserRequest)
  UC->>US: createUser(request)
  US->>UR: save(User)
  UR->>DB: insert users
  DB-->>UR: persisted user
  UR-->>US: user
  US-->>UC: user
  UC-->>UI: 201 UserResponse
```

## Create journal entry

```mermaid
sequenceDiagram
  participant UI as Browser (app.js)
  participant JEC as JournalEntryController
  participant JES as JournalEntryService
  participant UR as UserRepository
  participant JER as JournalEntryRepository
  participant DB as MongoDB

  UI->>JEC: POST /api/journal?userName=...
  JEC->>JES: createEntry(userName, JournalEntryRequest)
  JES->>UR: findByUserName(userName)
  UR->>DB: find users
  DB-->>UR: user
  UR-->>JES: user
  JES->>JER: save(JournalEntry)
  JER->>DB: insert journal_entries
  DB-->>JER: saved entry
  JER-->>JES: saved entry
  JES->>UR: save(user with DBRef entry)
  UR->>DB: update users
  DB-->>UR: ok
  UR-->>JES: ok
  JES-->>JEC: saved entry
  JEC-->>UI: 201 JournalEntryResponse
```

## Filter/search journal entries

```mermaid
sequenceDiagram
  participant UI as Browser (app.js)
  participant JEC as JournalEntryController
  participant JES as JournalEntryService
  participant UR as UserRepository
  participant DB as MongoDB

  UI->>JEC: GET /api/journal?userName=...&keyword=&sentiment=&category=&favouriteOnly=
  JEC->>JES: getEntriesForUser(userName, keyword, sentiment, category, favouriteOnly)
  JES->>UR: findByUserName(userName)
  UR->>DB: find users
  DB-->>UR: user (+ DBRef entries)
  UR-->>JES: user
  JES-->>JEC: filtered/sorted entries (in-memory)
  JEC-->>UI: 200 List<JournalEntryResponse>
```

## Dashboard summary load

```mermaid
sequenceDiagram
  participant UI as Browser (app.js)
  participant DC as DashboardController
  participant DS as DashboardService
  participant UR as UserRepository
  participant JER as JournalEntryRepository
  participant DB as MongoDB

  UI->>DC: GET /api/dashboard/summary
  DC->>DS: getSummary()
  DS->>UR: findAll()
  UR->>DB: find users
  DB-->>UR: users
  UR-->>DS: users
  DS->>JER: findAll()
  JER->>DB: find journal_entries
  DB-->>JER: entries
  JER-->>DS: entries
  DS-->>DC: DashboardSummaryResponse
  DC-->>UI: 200 DashboardSummaryResponse
```

