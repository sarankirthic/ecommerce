# E-Commerce Web Application

A simple e-commerce platform built with **Java**, **Spring Boot**, **MySQL**, and **Thymeleaf**. This application supports user registration and login, product catalog browsing, cart management, checkout, review posting, and order receipt generation.

---

## Tech Stack

- **Java 17+**
- **Spring Boot**
- **MySQL** (database)
- **Thymeleaf** (server-side templating)
- **Maven** (build tool)

---

## Features

- User registration and login
- Product catalog display
- Add to cart, view cart, and update cart
- Checkout with customer details and address validation
- View order receipt upon checkout
- Product and service review functionality

---

## Project Structure

| Layer         | Description                   | Example Files                          |
|---------------|------------------------------|----------------------------------------|
| Controller    | Handles web requests         | `CartController.java`, `ProductController.java`, `UserController.java` |
| Service       | Business logic and utilities | `CartService.java`, `ProductService.java`, etc.   |
| Model         | Data models/entities         | `User.java`, `Product.java`, `Cart.java`          |
| Repository    | Spring Data JPA interfaces   | `UserRepository.java`, `ProductRepository.java`   |
| Templates     | Front-end views              | `index.html`, `products.html`, `cart.html`, `register.html` |
| Static        | CSS, JS, images              | `static/` folder in `resources`        |

---

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.x
- MySQL 5.7/8.x

### Setup Instructions

1. **Clone the Repository**

    ```bash
    git clone https://github.com/yourusername/ecom-springboot-app.git
    cd ecom-springboot-app
    ```

2. **Configure MySQL Database**

- Create a database (e.g., `ecom_db`).
- Update `src/main/resources/application.properties` with these settings:

    ```bash
    spring.datasource.url=jdbc:mysql://localhost:3306/ecom_db
    spring.datasource.username=YOUR_MYSQL_USER
    spring.datasource.password=YOUR_MYSQL_PASSWORD
    spring.jpa.hibernate.ddl-auto=update
    ```

3. **Build and Run the Application**

    ```bash
    mvn spring-boot:run
    ```


4. **Open in Browser**

Navigate to `http://localhost:8001/` for the home page.

---

## Usage

- **Homepage:** `/` or `/home`
- **Product Catalog:** `/products`
- **Cart:** `/cart`
- **Checkout:** `/checkout`
- **User Registration:** `/register`
- **User Login:** `/login`
- **View Reviews:** `/reviews`

---

## Contribution

PRs are welcome! For major changes, please open an issue first to discuss what you’d like to change.

---

## License

This project is licensed under the MIT License.
