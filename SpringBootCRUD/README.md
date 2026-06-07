# Spring Boot CRUD API

A simple Spring Boot REST API project implementing CRUD operations using Spring Web, Spring Data JPA, and H2 Database.

## Features

* REST API development using Spring Boot
* CRUD Operations
* Layered Architecture

    * Controller Layer
    * Service Layer
    * Repository Layer
* Spring Data JPA Integration
* H2 In-Memory Database
* API Testing with Postman
* JSON Request & Response Handling

---

## Tech Stack

* Java
* Spring Boot
* Spring Web
* Spring Data JPA
* H2 Database
* Maven
* Postman

---

## Project Structure

```text
src
 └── main
     └── java
         └── com.demo.neeraj
             ├── controller
             ├── service
             ├── repository
             └── model
```

---

## API Endpoints

### Add Product

```http
POST /addProduct
```

### Get All Products

```http
GET /products
```

### Get Product By ID

```http
GET /product/{id}
```

### Update Product

```http
PUT /updateProduct
```

### Delete Product

```http
DELETE /deleteProduct/{id}
```

---

## Sample JSON

```json
{
  "proID": 1,
  "proName": "Laptop",
  "proAdd": "Hyderabad"
}
```

---

## Running the Project

1. Clone the repository
2. Open in IntelliJ IDEA
3. Run `NeerajApplication.java`
4. Open Postman and test APIs

---

## H2 Database Console

```text
http://localhost:9090/h2-console
```

### JDBC URL

```text
jdbc:h2:mem:neerajdb
```

---

## Learning Outcomes

* Understanding REST APIs
* Spring Boot project structure
* JPA & Hibernate basics
* Database connectivity
* Layered architecture implementation
* CRUD operation workflow

---

## Author

Neeraj Kumar