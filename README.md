# Library Management System

Terminal-based Java application demonstrating Strategy, Factory Method, Repository, Observer, Singleton, Adapter, and Command design patterns.

## Requirements

- Java 17+
- Maven 3.8+

## Run

```bash
mvn test
mvn package
java -jar target/library-management-system-1.0-SNAPSHOT.jar
```

The application stores data in memory and presents all input and output through the terminal.

## Package layout

- `model` - domain objects
- `factory` - library-item creation
- `strategy` - late-fee rules
- `repository` - in-memory persistence abstractions
- `observer` - availability notifications
- `singleton` - shared configuration and logging
- `adapter` - external book-information integration
- `command` - borrow, return, and reserve actions
- `service` - application use cases
- `ui` - terminal menu and entry point
- `exception` - safe, user-facing application errors

The terminal menu also includes options to view all loans or view the complete loan history for a specific member. Borrowing displays the due date, and returning displays the calculated late fee.
