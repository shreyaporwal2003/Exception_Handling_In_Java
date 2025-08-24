# Exception Handling in Java

## Introduction
Exception Handling in Java is a powerful mechanism that allows developers to handle runtime errors, ensuring the smooth execution of the program. It helps maintain the normal flow of the application even when unexpected events occur.

---

## What is an Exception?
An exception is an unwanted or unexpected event that disrupts the normal flow of a program. In Java, all exceptions are objects that derive from the `Throwable` class.

---

## Exception Hierarchy
- **Throwable**
  - **Error**: Serious issues that cannot be recovered (e.g., `OutOfMemoryError`, `StackOverflowError`).
  - **Exception**: Issues that can be handled programmatically.
    - **Checked Exceptions** (compile-time): Must be declared or handled (e.g., `IOException`, `SQLException`).
    - **Unchecked Exceptions** (runtime): Occur during execution and don’t need explicit handling (e.g., `NullPointerException`, `ArithmeticException`).

---

## Key Concepts

### Checked vs Unchecked Exceptions
- **Checked Exceptions**: Checked at compile-time. Example: `IOException`.
- **Unchecked Exceptions**: Occur at runtime. Example: `NullPointerException`.

### throw vs throws
- **throw**: Used to explicitly throw an exception inside a method or block.
- **throws**: Used in method declaration to specify which exceptions a method can throw.

### finally Block
- The `finally` block always executes regardless of exception occurrence.
- It can be skipped only if the JVM shuts down (e.g., `System.exit()`).

### Error vs Exception
- **Error**: Irrecoverable problems (e.g., hardware failure, JVM crash).
- **Exception**: Recoverable issues that can be handled in code.

### try without catch
- Possible if used with `finally` or in a try-with-resources block.

### Uncaught Exceptions
- If an exception is not caught, the program terminates abnormally.

### Importance of Exception Handling
- Prevents abnormal termination of programs.
- Improves reliability and robustness of applications.
- Helps in debugging and maintaining large applications.

### Try-with-Resources
- Introduced in Java 7 to automatically close resources (like files, sockets, DB connections).
- Ensures proper resource management without explicitly calling `close()`.

### Rethrowing Exceptions
- We can rethrow exceptions using `throw` after catching them.

### Why Not Catch Throwable?
- Catching `Throwable` also catches `Error`, which is not recommended as `Error` represents serious issues that should not be handled by applications.

---

## Exception Hierarchy (Text Form)


---

## Exception Hierarchy (Diagram Form)

```mermaid
classDiagram
    Throwable <|-- Error
    Throwable <|-- Exception

    Error <|-- OutOfMemoryError
    Error <|-- StackOverflowError

    Exception <|-- IOException
    Exception <|-- SQLException
    Exception <|-- ClassNotFoundException
    Exception <|-- RuntimeException

    RuntimeException <|-- NullPointerException
    RuntimeException <|-- ArithmeticException
    RuntimeException <|-- ArrayIndexOutOfBoundsException
