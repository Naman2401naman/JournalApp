# API surface

| Method | Route | Query params | Body | Response | Controller |
|---|---|---|---|---|---|
| GET | `/api/users` | - | - | `List<UserResponse>` | `UserController#getUsers()` |
| POST | `/api/users` | - | `CreateUserRequest` | `UserResponse` (201) | `UserController#createUser()` |
| GET | `/api/journal` | `userName` (required), `keyword`, `sentiment`, `category`, `favouriteOnly` | - | `List<JournalEntryResponse>` | `JournalEntryController#getEntries()` |
| POST | `/api/journal` | `userName` (required) | `JournalEntryRequest` | `JournalEntryResponse` (201) | `JournalEntryController#createEntry()` |
| PUT | `/api/journal/{entryId}` | `userName` (required) | `JournalEntryRequest` | `JournalEntryResponse` | `JournalEntryController#updateEntry()` |
| DELETE | `/api/journal/{entryId}` | `userName` (required) | - | 204 | `JournalEntryController#deleteEntry()` |
| GET | `/api/dashboard/summary` | - | - | `DashboardSummaryResponse` | `DashboardController#getSummary()` |

## Error handling

- `400` for `IllegalArgumentException` via `ApiExceptionHandler#handleIllegalArgument()`
- `409` for duplicate username via `ApiExceptionHandler#handleDuplicateKey()`
- `400` for validation errors via `ApiExceptionHandler#handleValidation()`

