# Recipes Application

## Overview
This application is designed to manage and store culinary recipes. Users can create, read, update, and delete (CRUD) recipes through an intuitive interface. It is built using **Spring MVC** for the web layer and **JPA (Java Persistence API)** for data persistence, ensuring a clean and scalable architecture.

## Key Features
- Add new recipes with details (e.g., ingredients, instructions, categories, etc...).
- View a list of all users recipes.
- Edit and delete existing recipes.
- Secure user authentication and role-based access control.
- Backend powered by Spring MVC and JPA.

---

## Technologies Used
- **Spring Framework** (Spring MVC, Spring Security, Spring Boot)
- **JPA** (Hibernate as the implementation)
- **PostgreSQL** 
- **Thymeleaf** for rendering the frontend
- **Maven** for dependency management
- **Java 17**

---

## Project Structure
The project is organized as follows:


### `controller`
This package contains the controllers responsible for handling HTTP requests and coordinating between the service layer and the view.
- **`AuthController`**: Manages user authentication and registration-related endpoints.
- **`RecipeController`**: Handles recipe-related operations like creating, updating, deleting, and viewing recipes.

### `dto`
Data Transfer Objects (DTOs) used to transfer data between the layers in a clean and structured way.
- **`RecipeDto`**: Represents data related to a recipe (e.g., title, ingredients, and instructions).
- **`RegistrationDto`**: Contains user registration details like username, password, and email.

### `model`
Holds the entity classes that represent the database tables.
- **`Recipe`**: Entity class for storing recipe details (e.g., title, ingredients, and preparation instructions).
- **`Role`**: Represents user roles (e.g., ADMIN, USER) for role-based access control.
- **`UserEntity`**: Entity class for storing user details like username, password, and assigned roles.

### `repository`
Defines the interfaces for database operations. These extend `JpaRepository` to enable CRUD operations without writing boilerplate code.
- **`RecipeRepository`**: Repository for managing `Recipe` entities.
- **`RoleRepository`**: Repository for managing `Role` entities.
- **`UserRepository`**: Repository for managing `UserEntity` entities.

### `security`
Contains classes related to user authentication and security configuration.
- **`CustomUserDetailsService`**: Implements `UserDetailsService` to load user-specific data for authentication.
- **`SecurityConfig`**: Configures Spring Security, including URL access rules and authentication mechanisms.
- **`SecurityUtil`**: Provides utility methods for handling security-related operations like fetching the current user.

### `service`
Defines the business logic of the application.
- **`RecipeService`**: Interface defining methods for recipe-related operations.
- **`UserService`**: Interface defining methods for user-related operations.

### `service.impl`
Implements the service interfaces, encapsulating the business logic.
- **`RecipeServiceImpl`**: Implements the `RecipeService` for managing recipes.
- **`UserServiceImpl`**: Implements the `UserService` for managing users.

### `resources`
Contains static files, templates, and application configuration.
- **`static`**: Stores static assets like CSS, JavaScript, and images.
- **`resources.templates`**: Contains Thymeleaf templates for rendering views.


---

## Architecture: MVC
### Model-View-Controller (MVC)
The application follows the **MVC pattern**, which separates concerns:
1. **Model**: Represents the data and business logic of the application. In this project, classes in the `model` package (`Role`, `Recipe`, `UserEntity`) form the model layer.
2. **View**: Handles the user interface. This is implemented using Thymeleaf templates in the `resources/templates` folder.
3. **Controller**: Manages user input and coordinates between the Model and View. Controllers are found in the `controller` package.

### How It Works:
1. **User Interaction**:
    - A user interacts with the application through the **View**. For example, submitting a form on `recipes-create.html` to add a recipe.

2. **Controller Processing**:
    - The `RecipeController` receives the form data via an HTTP POST request mapped to `/recipes/new`.
    - It converts the input into a `RecipeDto` and calls the `RecipeService`.

3. **Business Logic Execution**:
    - The `RecipeServiceImpl` validates the data and transforms the `RecipeDto` into a `Recipe` entity.
    - It then calls the `RecipeRepository` to save the entity in the database.

4. **Database Interaction**:
    - The `RecipeRepository` performs the save operation using JPA. 

5. **Returning Data to the User**:
    - The `RecipeController` retrieves the updated list of recipes and passes it to `recipes-list.html` for rendering.
    - The user sees the new recipe added to the list.

---

## Data Persistence: JPA 
**JPA (Java Persistence API)** is used to map Java objects to database tables. Hibernate is used as the JPA provider in this project.

### Key Concepts in JPA:
1. **Entity**: A class annotated with `@Entity` that maps to a database table (e.g., `Recipe` class).
2. **Repository**: Interfaces extending `JpaRepository` to perform CRUD operations on entities without writing SQL.
3. **Relationships**: Annotations like `@OneToMany`, `@ManyToOne`, and `@ManyToMany` define how entities relate to each other.

### Example from the Project:
```java
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "recipes")


public class Recipe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String photoUrl;
    private String dishType;
    private String ingredients;
    private String preparationTime;
    private String instructions;

    @ManyToOne
    @JoinColumn(name = "created_by", nullable = false)
    private UserEntity createdBy;
}
```
In this example:
- `@Entity` maps the `Recipe` class to a `recipes` table in the database.

---


## Future Improvements
- Add an easy image uploads for recipes.
- Implement advanced search and filtering capabilities.
- Adding a personal page for the user
- Enable detailed user analytics and recipe statistics.


