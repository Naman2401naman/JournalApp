# Data model (MongoDB)

## Collections

### `users` (`com.example.journalApp.entity.User`)

Likely document shape:

- `id`: string (Mongo `_id`)
- `userName`: string (**unique**, indexed)
- `email`: string
- `password`: string
- `sentimentAnalysis`: boolean
- `createdAt`: datetime
- `roles`: array of string
- `journalEntries`: array of DBRefs to `journal_entries` (`@DBRef List<JournalEntry>`)

### `journal_entries` (`com.example.journalApp.entity.JournalEntry`)

Document shape:

- `id`: string (Mongo `_id`)
- `title`: string
- `content`: string
- `createdAt`: datetime
- `updatedAt`: datetime
- `sentiment`: enum name (string) or embedded enum value (Spring Data stores enums as strings by default)
- `category`: enum name (string)
- `favourite`: boolean

## Relationships

- `User.journalEntries` is a `@DBRef` list pointing to `journal_entries`.
- Writes update both collections when creating/deleting entries (entry saved/deleted + user DBRef list updated).

## Indexes / constraints

- `User.userName` has `@Indexed(unique = true)` (enforced via MongoDB unique index).

