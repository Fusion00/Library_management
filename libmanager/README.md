# Library Management System

## Overview
This is an in-memory Java application built to manage library operations, including book inventory, patron records, and lending processes. The primary goal of this project is to demonstrate Object-Oriented Programming (OOP) concepts, SOLID principles, and standard software design patterns.

## Features
* **Book Management:** Add, remove, update, and search for books by title or author.
* **Patron Management:** Register library members and track their borrowing history.
* **Lending Operations:** Handle book checkouts and returns, including availability validation.
* **Multi-branch Support:** Manage multiple library branches and transfer books between them.
* **Reservation System:** Allow patrons to reserve checked-out books and receive notifications when they are returned.
* **Recommendation System:** Suggest books to patrons based on their borrowing history.

## Project Structure
```text
com.airtribe.libmanager
    ├── Constants
    │   └── AppConstants.java
    ├── entity
    │   ├── Book.java
    │   ├── LibraryBranch.java
    │   └── Patron.java
    ├── exception
    │   ├── BookNotAvailableException.java
    │   └── BookNotFoundException.java
    ├── interfaces
    │   ├── BookReturnObserver.java
    │   └── SearchStrategy.java
    ├── service
    │   ├── BookService.java
    │   ├── BranchTransferService.java
    │   ├── LendingService.java
    │   ├── PatronService.java
    │   ├── RecommendationService.java
    │   └── ReservationService.java
    ├── util
    │   ├── AuthorSearchStrategy.java
    │   ├── SearchStrategyFactory.java
    │   └── TitleSearchStrategy.java
    └── Main.java
```

## Design Patterns Used
* **Strategy Pattern:** Implemented in the `util` package (`AuthorSearchStrategy`, `TitleSearchStrategy`) to separate search algorithms from the core service, satisfying the Open/Closed Principle.
* **Factory Pattern:** Used in `SearchStrategyFactory` to encapsulate the logic for instantiating the correct search strategy.
* **Observer Pattern:** Applied through `BookReturnObserver` and `ReservationService` to build the notification system for reserved books.

## How to Run in IntelliJ IDEA
1. Open IntelliJ IDEA and select **File > Open**, then choose the cloned project folder.
2. Ensure the `src` folder is recognized as the source directory (Right-click `src` > **Mark Directory as > Sources Root**).
3. Open `com.airtribe.libmanager/Main.java`.
4. Click the green **Run** arrow next to the `main` method to execute the application.

## Architecture & Design Patterns

Here is the class diagram illustrating the system architecture and design patterns:

```mermaid
classDiagram
%% Entities
class Book {
-String title
-String author
-String isbn
-int publicationYear
-boolean isAvailable
+getters()
+setters()
}
class Patron {
-String id
-String name
-List~Book~ borrowingHistory
+getters()
+setters()
}
class LibraryBranch {
-String branchId
-String branchName
-List~Book~ inventory
}

    %% Interfaces
    class SearchStrategy {
        <<interface>>
        +search(List~Book~ books, String query) List~Book~
    }
    class BookReturnObserver {
        <<interface>>
        +onBookReturned(Book book)
    }

    %% Strategy & Factory Patterns (util)
    class TitleSearchStrategy {
        +search(List~Book~ books, String query) List~Book~
    }
    class AuthorSearchStrategy {
        +search(List~Book~ books, String query) List~Book~
    }
    class SearchStrategyFactory {
        +getStrategy(String searchType) SearchStrategy
    }

    SearchStrategy <|.. TitleSearchStrategy
    SearchStrategy <|.. AuthorSearchStrategy
    SearchStrategyFactory ..> SearchStrategy : creates

    %% Services
    class BookService {
        -List~Book~ books
        +addBook(Book book)
        +removeBook(String isbn)
        +updateBook(Book book)
        +getAllBooks() List~Book~
    }
    class PatronService {
        -List~Patron~ patrons
        +addPatron(Patron patron)
        +updatePatron(Patron patron)
        +getPatron(String id) Patron
    }
    class LendingService {
        -BookService bookService
        -ReservationService reservationService
        +checkoutBook(String isbn, Patron patron)
        +returnBook(String isbn)
    }
    class ReservationService {
        -Map~String, List~Patron~~ reservations
        +reserveBook(String isbn, Patron patron)
        +onBookReturned(Book book)
    }
    class RecommendationService {
        +recommendBooks(Patron patron, List~Book~ inventory) List~Book~
    }
    class BranchTransferService {
        +transferBook(String isbn, LibraryBranch source, LibraryBranch destination)
    }

    %% Relationships
    BookReturnObserver <|.. ReservationService
    LendingService --> BookService : uses
    LendingService --> ReservationService : notifies
    BookService --> Book : manages
    PatronService --> Patron : manages
    BranchTransferService --> LibraryBranch : modifies