# E-Commerce Application

A simple backend application simulating an e-commerce platform. Built with **Spring Boot**, **Hibernate**, and **H2** database.

## Features

- Add and view products
- Manage cart (add/view)
- Simulate checkout/payment

---

## Technologies Used

- Java 17+
- Spring Boot
- Spring Web
- Spring Data JPA (Hibernate)
- H2 In-Memory Database
- Maven

---

## API Endpoints

| Method | Endpoint             | Description               |
|--------|----------------------|---------------------------|
| GET    | `/products`          | View all products         |
| POST   | `/products`          | Add a product             |
| GET    | `/products/{id}`     | View product by ID        |
| POST   | `/cart`              | Add item to cart          |
| GET    | `/cart`              | View cart items           |
| POST   | `/cart/checkout`     | Simulate checkout/payment |

---

H2 Database Console

- URL: http://localhost:8080/h2-console
- JDBC URL: jdbc:h2:mem:ecommerce
- Username: sa
- Password: (leave blank)

How to Run the Project

1. Clone the repository
   ```bash
   git clone https://github.com/yourusername/ecommerce-app.git
   cd ecommerce-app
   
2. Build the project
   ```bash
   mvn clean install
   
3. Run the application
   ```bash
   mvn spring-boot:run

