# Domain / class diagram (LLD)

```mermaid
classDiagram
  direction LR

  class User {
    String id
    String userName
    String email
    boolean sentimentAnalysis
    String password
    LocalDateTime createdAt
    List~JournalEntry~ journalEntries
    List~String~ roles
  }

  class JournalEntry {
    String id
    String title
    String content
    LocalDateTime createdAt
    LocalDateTime updatedAt
    EntrySentiment sentiment
    EntryCategory category
    boolean favourite
  }

  class EntryCategory
  class EntrySentiment

  class CreateUserRequest {
    String userName
    String email
    String password
    boolean sentimentAnalysis
  }

  class UserResponse {
    String id
    String userName
    String email
    boolean sentimentAnalysis
    LocalDateTime createdAt
    List~String~ roles
  }

  class JournalEntryRequest {
    String title
    String content
    EntrySentiment sentiment
    EntryCategory category
    boolean favourite
  }

  class JournalEntryResponse {
    String id
    String title
    String content
    String sentiment
    String category
    boolean favourite
    LocalDateTime createdAt
    LocalDateTime updatedAt
  }

  class DashboardSummaryResponse {
    int totalUsers
    int totalEntries
    long todayEntries
    String mostActiveUser
    Map~String,Long~ categoryBreakdown
    Map~String,Long~ sentimentBreakdown
  }

  class UserController
  class JournalEntryController
  class DashboardController

  class UserService
  class JournalEntryService
  class DashboardService

  class UserRepository
  class JournalEntryRepository

  User "1" o-- "*" JournalEntry : @DBRef journalEntries

  UserController --> UserService
  JournalEntryController --> JournalEntryService
  DashboardController --> DashboardService

  UserService --> UserRepository
  JournalEntryService --> UserRepository
  JournalEntryService --> JournalEntryRepository
  DashboardService --> UserRepository
  DashboardService --> JournalEntryRepository

  UserController ..> CreateUserRequest
  UserController ..> UserResponse
  JournalEntryController ..> JournalEntryRequest
  JournalEntryController ..> JournalEntryResponse
  DashboardController ..> DashboardSummaryResponse
```

