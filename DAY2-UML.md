
classDiagram

    class LibraryItem {
        <<abstract>>
        -String id
        -String title
        +LibraryItem(String id, String title)
        +getId() String
        +getTitle() String
    }

    class Book {
        -String author
        -String isbn
        -BookStatus status
        +Book(String id, String title, String author, String isbn)
        +getAuthor() String
        +getIsbn() String
        +getStatus() BookStatus
        +setStatus(BookStatus status) void
    }

    class Member {
        -String memberId
        -String name
        -String email
        +Member(String memberId, String name, String email)
        +getMemberId() String
        +getName() String
        +getEmail() String
    }

    class Loan {
        -String loanId
        -Book book
        -Member member
        -LocalDate borrowDate
        -LocalDate dueDate
        +Loan(String loanId, Book book, Member member, LocalDate borrowDate, LocalDate dueDate)
        +getLoanId() String
        +getBook() Book
        +getMember() Member
        +getBorrowDate() LocalDate
        +getDueDate() LocalDate
    }

    class BookStatus {
        <<enumeration>>
        AVAILABLE
        BORROWED
        RESERVED
    }

    class Repository~T~ {
        <<interface>>
        +save(T item) void
        +findById(String id) T
        +delete(String id) void
    }

    LibraryItem <|-- Book : extends
    Loan --> Book : references
    Loan --> Member : references
    Book --> BookStatus : uses
