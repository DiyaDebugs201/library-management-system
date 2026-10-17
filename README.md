# Library Management System — Java OOP Project

A console-based library management system designed to teach object-oriented programming and introductory software design.

## Requirements
- Java 17 or later (uses `LocalDate`)
- No external dependencies

## Run
From this directory:

```bash
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out library.Main
```


## Features in this starter version
- Add and search books
- Register student and faculty members
- Borrow and return books
- Enforce member-specific borrowing limits
- Calculate overdue fines
- Keep loan history in memory

## Important design choices
- `Book`, `Member`, and `Loan` represent domain concepts.
- `Member` is abstract; `StudentMember` and `FacultyMember` provide different borrowing limits.
- `BookRepository` is an interface, so the service does not depend directly on a particular storage implementation.
- `LibraryService` coordinates use cases.
- `FineCalculator` makes fine calculation replaceable.
- `Main` is a small composition root/demo, not where business rules should live.

This is an educational starter project. Data is not persisted after the program exits, and the demo does not include a database, web API, authentication, or production-grade concurrency handling.
