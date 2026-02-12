# Book Management System - Servlet Application

## Overview
This is a Java Servlet-based web application for managing books and authors. The application allows users to add new books and view existing book details.

## Features
- **Add Book**: Add new books with ISBN, name, type, author, and cost
- **View Book**: Search and view book details by ISBN
- **Author Validation**: Ensures the author exists before adding a book

## Technology Stack
- Java Servlet API (Jakarta EE)
- DAO Pattern for database operations
- Service Layer (Administrator)
- Bean classes for data representation

## Project Structure
```
com.wipro.book.servlet
├── MainServlet.java         # Main servlet handling requests
├── bean
│   ├── BookBean.java        # Book entity
│   └── AuthorBean.java      # Author entity
├── dao
│   └── AuthorDAO.java       # Author data access object
└── service
    └── Administrator.java   # Business logic layer
```

## Servlet Operations

### Add Book Operation
- **Operation**: `add`
- **Parameters**: 
  - `isbn` - Book ISBN
  - `BookName` - Book name
  - `BookType` - Book type (single character)
  - `AuthorName` - Author name
  - `BookCost` - Book cost (float)
- **Response**:
  - `SUCCESS` → Redirects to success.html
  - `INVALID` → Redirects to invalid.html (author not found)
  - `FAILURE` → Redirects to failure.html

### View Book Operation
- **Operation**: `view`
- **Parameters**: 
  - `value` - ISBN of the book to view
- **Response**: Displays book details or "Book Not Found" message

## Screenshots

### Menu

<img width="908" height="375" alt="image" src="https://github.com/user-attachments/assets/f1a004de-f132-456f-9f84-57ad63932a79" />


### Add Book Form
<img width="788" height="493" alt="image" src="https://github.com/user-attachments/assets/ec17d47a-edac-4af3-83fc-54ee24567d93" />

*Screenshot of the add book form*

### Add Book Success

<img width="846" height="332" alt="image" src="https://github.com/user-attachments/assets/47126728-e780-4785-8d50-9ea6a85ea574" />

*Screenshot showing successful book addition*

### View Book Form
<img width="733" height="271" alt="image" src="https://github.com/user-attachments/assets/c03db937-440b-40d8-b845-6ebe6f7e5fa2" />

*Screenshot of the view book search form*

### View Book Result
<img width="1851" height="419" alt="image" src="https://github.com/user-attachments/assets/b7431b42-8559-4e9b-8632-b73f36311786" />

*Screenshot displaying book details*


## Setup Instructions

1. **Prerequisites**
   - Java JDK 11 or higher
   - Apache Tomcat 10+ (Jakarta EE compatible)
   - IDE (Eclipse/IntelliJ IDEA)

2. **Deployment**
   - Build the project
   - Deploy WAR file to Tomcat webapps directory
   - Access the application at: `http://localhost:8080/[context-path]/`

3. **Configuration**
   - Ensure database connection is properly configured in DAO classes
   - Update servlet mapping if needed in web.xml or annotations

## Usage

### Adding a Book
1. Navigate to the add book form
2. Enter book details (ISBN, name, type, author, cost)
3. Select operation as "add"
4. Submit the form
5. System validates author and adds the book

### Viewing a Book
1. Navigate to the view book form
2. Enter the ISBN of the book
3. Select operation as "view"
4. Submit to view book details

## Error Handling
- **INVALID**: Returned when the specified author does not exist in the system
- **FAILURE**: Returned when book addition fails due to database or validation errors
- **Book Not Found**: Displayed when searching for a non-existent ISBN

## Notes
- Ensure authors are added to the database before adding books
- ISBN should be unique for each book
- Book type is a single character field

## Author
Wipro Book Management Team

## Version
1.0.0
