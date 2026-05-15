# Architecture

```mermaid
flowchart LR
  Browser[Browser UI\nindex.html + app.js + styles.css]

  subgraph SpringBoot[Spring Boot App :8081]
    UserController[UserController\n/api/users]
    JournalEntryController[JournalEntryController\n/api/journal]
    DashboardController[DashboardController\n/api/dashboard]

    UserService[UserService]
    JournalEntryService[JournalEntryService]
    DashboardService[DashboardService]

    UserRepository[UserRepository]
    JournalEntryRepository[JournalEntryRepository]

    ApiExceptionHandler[ApiExceptionHandler\n@RestControllerAdvice]
    SecurityConfig[SecurityConfig\nSecurityFilterChain]
  end

  Mongo[(MongoDB\njournaldb)]

  Browser -->|fetch| UserController
  Browser -->|fetch| JournalEntryController
  Browser -->|fetch| DashboardController

  UserController --> UserService --> UserRepository --> Mongo
  JournalEntryController --> JournalEntryService --> UserRepository
  JournalEntryService --> JournalEntryRepository --> Mongo
  DashboardController --> DashboardService --> UserRepository
  DashboardService --> JournalEntryRepository
```

