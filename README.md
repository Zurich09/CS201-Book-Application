# CS 201 – Book Application

## Project Description

The Book Application is a Java-based command-line application that helps users keep track of what books they have read and organize it based on different attributes such as genre, title author, etc. The application supports printed and audiobooks. Users enter the books and the application computes the cost based on pages or duration depending on the type of book.

This project demonstrates object-oriented programming through encapsulation, inheritance, polymorphism, and abstraction.

## Features

- Add printed books and audiobooks.
- Display all stored books and their details.
- Search by title, author, genre, or book type.
- Sort books by title, author, genre, cost, or book type.
- Calculate total costs, average pages, average audiobook duration, and genre counts.
- Display the last six books added to the application.
- Display the last three printed books and audiobooks.
- Save and load book data using a text file.
- Validate user input.

## How to Run

### Requirements

- Java Development Kit (JDK 8 or later)
- Terminal or command prompt

### Compilation

Open a terminal in the project directory and compile the Java files:

```bash
javac *.java
```

### Running the Application

```bash
java BookApplication
```

The application will display a menu that allows the user to access its features.

## Design Explanation

The application consists of six Java classes and interfaces, each with a specific responsibility.

| Class | Responsibility |
|---|---|
| BookInterface | Defines the common operations required by the book application. |
| Book | Abstract class that stores common book information and implements searching and statistical calculations. |
| PrintedBook | Extends Book and handles page counts, printed book costs, and recently added printed books. |
| AudioBook | Extends Book and handles audiobook duration, costs, and recently added audiobooks. |
| BookFileHandler | Handles saving and loading book information using a text file. |
| BookApplication | Provides the command-line interface and connects the user to the application's functionality. |

## Object-Oriented Programming Concepts

### Encapsulation

Book information is stored in private variables and accessed through public getter methods.

### Inheritance

PrintedBook and AudioBook inherit common attributes and methods from the abstract Book class.

### Polymorphism

PrintedBook and AudioBook override the getCost() method to calculate costs differently. Both types of books can be stored and accessed using Book references.

### Abstraction

BookInterface defines the application's common operations, while the abstract Book class provides shared functionality and requires subclasses to implement their own cost calculations.

## Cost Calculations

- Printed books: $0.50 per page.
- Audiobooks: $0.25 per minute.

## File Persistence

The application saves book information to books.txt. Users can load previously saved books after restarting the application. Loading rebuilds the appropriate book objects and restores their information.

## UML Class Diagram

The UML class diagram is included in this repository and shows the relationships and attributes of the application's classes.

## Course Information

CS 201 – Accelerated Introduction to Computer Science

Illinois Institute of Technology

Fall 2026