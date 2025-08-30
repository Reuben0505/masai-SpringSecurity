# Library Management System

A Spring Boot application demonstrating Spring Security with role-based access control.

## Features

- **Multi-role Authentication**: Admin, Librarian, Student, Guest roles
- **Role-based Access Control**: Different permissions for each role
- **Book Management**: CRUD operations with proper security
- **Reservation System**: Students can reserve books, librarians can approve
- **Method-level Security**: @PreAuthorize and @PostAuthorize annotations
- **Custom Login/Logout**: Thymeleaf templates with error handling
- **Remember Me**: Session persistence functionality

## How to Run

1.Run: `mvn spring-boot:run`
2.Access: http://localhost:8080


### Public Endpoints (No authentication)
- `GET /` - Home page
- `GET /about` - About page
- `GET /login` - Login page
- `GET /books/public` - Public book catalog

### Student Access (STUDENT role)
- `GET /books` - View all books
- `GET /books/{id}` - View book details
- `POST /books/{id}/reserve` - Reserve a book

### Librarian Access (LIBRARIAN + STUDENT permissions)
- `POST /books` - Add new book
- `PUT /books/{id}` - Update book
- `GET /reservations` - View all reservations
- `POST /reservations/{id}/approve` - Approve/reject reservations

### Admin Access (ADMIN + all previous permissions)
- `DELETE /books/{id}` - Delete book
- `GET /admin/users` - View all users
- `GET /admin/reports` - Access admin reports

## Security Features

- BCrypt password encoding
- In-memory user management
- Method-level security with @PreAuthorize/@PostAuthorize
- Custom access denied handling
- CSRF protection
- Remember me functionality
- Session management

## Testing

Run tests with: `mvn test`

Tests cover:
- Public endpoint accessibility
- Role-based access control
- Authentication success/failure
- Method-level security

## Architecture

The application follows standard Spring Boot architecture:
- **Controllers**: Handle HTTP requests and responses
- **Services**: Business logic with security annotations
- **Repositories**: Data access layer (in-memory)
- **Models**: Data entities with Lombok
- **Configuration**: Security setup and beans
- **Templates**: Thymeleaf views with Spring Security integration