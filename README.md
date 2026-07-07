## 🏗️ Project Architecture & File Structure

This repository contains the backend implementation of a Movie Rental System, developed as an academic project for the Universidad de las Fuerzas Armadas-ESPE. 

The application follows a strict **Multitier (Layered) Architecture** to ensure separation of concerns, scalability, and maintainability. The codebase is organized into specific domain packages to clearly separate HTTP routing, business logic, and database access:

*   **`controller/`**: Handles incoming HTTP requests, validates input DTOs, and returns HTTP responses. Contains absolutely no business logic or direct database calls.
*   **`service/`**: The "brain" of the application. Contains all business rules, inventory availability calculations, and transactional boundaries (`@Transactional`).
*   **`repository/`**: Interfaces extending Spring Data JPA for direct PostgreSQL database interactions.
*   **`entity/`**: Java classes mapping exactly to the custom Sakila database tables.
*   **`dto/` & `mapper/`**: Data Transfer Objects to ensure internal database entities are never exposed to the client, along with mappers to translate between them safely.
*   **`security/`**: JWT token generation, stateless authentication filters, and role-based access control (RBAC).
*   **`exception/`**: Custom exceptions and a Global Exception Handler (`@RestControllerAdvice`) to provide clean, stack-trace-free JSON error responses.

Below is the complete file tree of the application highlighting this structure:

# File Tree: Database Connection Management

**Generated:** 7/7/2026, 0:05:28
**Root Path:** `c:\Users\LENOVO LOQ\Desktop\Database Connection Management`

```
├── 📁 .github
│   └── 📁 modernize
│       └── 📁 java-upgrade
│           ├── 📁 hooks
│           │   └── 📁 scripts
│           │       ├── 📄 recordToolUse.ps1
│           │       └── 📄 recordToolUse.sh
│           └── ⚙️ .gitignore
└── 📁 sakila-rental
    ├── 📁 .mvn
    │   ├── ⚙️ jvm.config
    │   └── ⚙️ maven.config
    ├── 📁 sql
    ├── 📁 src
    │   └── 📁 main
    │       ├── 📁 java
    │       │   └── 📁 com
    │       │       └── 📁 espe
    │       │           └── 📁 sakilarental
    │       │               ├── 📁 configuration
    │       │               │   ├── ☕ DataInitializer.java
    │       │               │   ├── ☕ OpenApiConfig.java
    │       │               │   ├── ☕ PasswordConfig.java
    │       │               │   └── ☕ SecurityConfig.java
    │       │               ├── 📁 controller
    │       │               │   ├── ☕ AuthController.java
    │       │               │   ├── ☕ CategoryController.java
    │       │               │   ├── ☕ FilmController.java
    │       │               │   ├── ☕ InventoryController.java
    │       │               │   └── ☕ RentalController.java
    │       │               ├── 📁 dto
    │       │               │   ├── ☕ AdminRentalResponse.java
    │       │               │   ├── ☕ AuthResponse.java
    │       │               │   ├── ☕ CategoryRequest.java
    │       │               │   ├── ☕ CategoryResponse.java
    │       │               │   ├── ☕ ErrorResponse.java
    │       │               │   ├── ☕ FilmCreateRequest.java
    │       │               │   ├── ☕ FilmResponse.java
    │       │               │   ├── ☕ FilmUpdateRequest.java
    │       │               │   ├── ☕ InventoryRequest.java
    │       │               │   ├── ☕ InventoryResponse.java
    │       │               │   ├── ☕ LoginRequest.java
    │       │               │   ├── ☕ RegisterRequest.java
    │       │               │   ├── ☕ RentalItemRequest.java
    │       │               │   ├── ☕ RentalRequest.java
    │       │               │   └── ☕ RentalResponse.java
    │       │               ├── 📁 entity
    │       │               │   ├── ☕ Category.java
    │       │               │   ├── ☕ Film.java
    │       │               │   ├── ☕ FilmCategory.java
    │       │               │   ├── ☕ Inventory.java
    │       │               │   ├── ☕ Rental.java
    │       │               │   ├── ☕ Role.java
    │       │               │   └── ☕ User.java
    │       │               ├── 📁 exception
    │       │               │   ├── ☕ BadRequestException.java
    │       │               │   ├── ☕ ConflictException.java
    │       │               │   ├── ☕ ForbiddenException.java
    │       │               │   ├── ☕ GlobalExceptionHandler.java
    │       │               │   ├── ☕ ResourceNotFoundException.java
    │       │               │   └── ☕ UnauthorizedException.java
    │       │               ├── 📁 mapper
    │       │               │   ├── ☕ CategoryMapper.java
    │       │               │   ├── ☕ FilmMapper.java
    │       │               │   └── ☕ RentalMapper.java
    │       │               ├── 📁 repository
    │       │               │   ├── ☕ CategoryRepository.java
    │       │               │   ├── ☕ FilmCategoryRepository.java
    │       │               │   ├── ☕ FilmRepository.java
    │       │               │   ├── ☕ InventoryRepository.java
    │       │               │   ├── ☕ RentalRepository.java
    │       │               │   ├── ☕ RoleRepository.java
    │       │               │   └── ☕ UserRepository.java
    │       │               ├── 📁 security
    │       │               │   ├── ☕ AuthenticatedUserProvider.java
    │       │               │   ├── ☕ CustomUserDetailsService.java
    │       │               │   ├── ☕ JwtAuthenticationFilter.java
    │       │               │   ├── ☕ JwtUtil.java
    │       │               │   └── ☕ UserPrincipal.java
    │       │               ├── 📁 service
    │       │               │   ├── ☕ AuthService.java
    │       │               │   ├── ☕ CategoryService.java
    │       │               │   ├── ☕ FilmService.java
    │       │               │   ├── ☕ InventoryService.java
    │       │               │   └── ☕ RentalService.java
    │       │               └── ☕ SakilaRentalApplication.java
    │       └── 📁 resources
    │           └── 📄 application.properties
    ├── ⚙️ .env.example
    ├── ⚙️ .gitignore
    └── ⚙️ pom.xml
```

---
*Generated by FileTree Pro Extension*
