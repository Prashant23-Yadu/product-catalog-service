# 🚀  Product Catalogue Service

[![Code Version](https://img.shields.io/badge/Version-1.0.0-informational.svg)](https://github.com/YourRepo/releases)
[![Java](https://img.shields.io/badge/Java-17+-blue.svg)](https://www.java.com)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Persistence](https://img.shields.io/badge/Database-MySQL-orange.svg)](https://www.mysql.com)

---

## 🎯 Objective

This Project fulfills the requirement to build a robust Spring Boot backend for product catalogue management. The project aims to demonstrate proficiency in REST API design, data validation, and maintaining a clean, layered architecture.

## 🛠️ 1. Technical Stack and Configuration

| Category | Component | Detail |
| :--- | :--- | :--- |
| **Backend Core** | Java, Spring Boot | Java 17, Spring Boot 3.x |
| **Data Access** | JPA, Hibernate | Spring Data JPA is used for ORM. |
| **Persistence** | **MySQL** | Chosen for demonstrating practical database integration. |
| **Build Tool** | Maven | Standard dependency management. |

🚀 Features

Add products

Search products by name

Filter products by category

Sort products by price (ascending/descending)

Calculate total inventory value

Clean and maintainable layered architecture

### 🔑 Database Setup

The service uses MySQL for storage. **You must configure your connection details** in `src/main/resources/application.properties`:

```properties
# MySQL Connection Details
spring.datasource.url=jdbc:mysql://localhost:3306/catalogdb?useSSL=false
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password

# Schema Management Choice (How the schema is managed )
spring.jpa.hibernate.ddl-auto=update 

⚙️ 2. How to Build and Run the Application
   Prerequisites
   Java 17+
   Maven
   Running MySQL Server

Steps
1. Clone the Project:

git clone [https://github.com/Prashant23-Yadu/product-catalog-service.git]
cd phasezero-catalog-service

2. Configure Database: Ensure MySQL credentials are correct.

3. Build (Compile and Package):
mvn clean install
mvn spring-boot:run

4. Open Postman and test APIs:
Base URL: http://localhost:8080/products

The API will be available at http://localhost:8080.

🏛️ 3. Design and Architecture
The solution uses a traditional, clean three-tier architecture to maintain separation of concerns.

Layer   	     Primary Class(es)	     Responsibility
Controller	   ProductController	     Handling HTTP requests and responses, mapping to service calls.

Service	        ProductService	       Implementing all business logic and rules.

Repository	    ProductRepository	     Containing storage code (data access layer).

4. Available Endpoints
The API supports all six core operations

Method	    Endpoint	                Description & Requirements
🟢 POST   	/products	                1. Add Product: Creates a product. Enforces all             
                                      defined business rules and validations
📚 GET	    /products                 2. List All: Returns the full list of all products currently stored.

⬆️ GET	    /products?sort=price      5. Sort: Returns the list of all products sorted by price in ascending order.

🔎 GET	/products/search?name={text}  3. Search by Name: Finds products whose partName contains the given text (case-insensitive).

🏷️ GET  /products/filter?category={name}  4. Filter by Category: Returns all products belonging to a specified category.

💰 GET	/products/inventory/value      6. Calculate Inventory Value: Computes the total inventory value using the formula: sum of ($\text{price} \times \text{stock}$) for all products12.


📬 6. Example Requests & Error Handling

A. Success: Creation and Normalization (Example 1)

Business Rule Enforced: partName must be stored in lowercase (normalized).

Request: POST /products
{
    "partNumber": "PN-XYZ",
    "partName": "SUPER SEALING GASKET",
    "category": "HARDWARE",
    "price": 5.50,
    "stock": 500
}

Response (HTTP Status: 201 Created)
{
    "id": 1, 
    "partNumber": "PN-XYZ",
    "partName": "super sealing gasket", /* Saved in lowercase */
    "category": "HARDWARE",
    "price": 5.5,
    "stock": 500
}

B. Error Handling (Example 2 & 3)

Error Case	      Status Code   	Requirement Enforced

Duplicate Part    409 Conflict    No duplicate partNumber is allowed.
Number

Missing/Negative   400 Bad Request  price and stock cannot be negative / Required fields cannot be missing.
Field

400 Bad Request Response Example (for missing partNumber and negative price):
{
    "status": 400,
    "error": "Bad Request",
    "message": "Validation Failed: price: Price cannot be negative., partNumber: Part number is required."
}

7. Assumptions and Limitations

Persistence: MySQL was chosen for persistence over an in-memory structure.
Schema Management: We used spring.jpa.hibernate.ddl-auto=update.
API Scope: The API was strictly limited to the 6 core functionalities required. Update/Delete operations were not implemented.


7. Assumptions and Limitations (Enhanced)
Persistence: MySQL was chosen for persistence over an in-memory structure to demonstrate practical integration with a relational database using Spring Data JPA.

Schema Management: We used spring.jpa.hibernate.ddl-auto=update. Limitation: In a production environment, this setting is too risky as it automatically modifies the schema. For enterprise deployment, we would switch this to validate and use dedicated migration tools like Flyway or Liquibase for safe, version-controlled schema changes.

Concurrency Handling: For simplicity and due to the assignment scope, basic JPA transactional management is assumed to handle concurrency. Limitation: For high-volume transaction endpoints (like stock updates), we would implement more robust solutions such as Optimistic Locking (using a version field in the Product entity) to prevent lost updates.

Data Consistency: The search, filter, and calculate functions currently query the live database on every request. Limitation: In a high-performance scenario, the List All, Search, and Filter endpoints would benefit significantly from a caching layer (e.g., Redis) to reduce database load and improve read latency.

API Scope: The API was strictly limited to the 6 core functionalities required. Update/Delete operations were not implemented. Assumption: Price and stock validation (non-negative checks) are handled solely in the DTO layer for quick feedback, but they are implicitly protected by the service layer's business logic.

Performance: All search/filter logic is performed in the database layer via JPA query methods (e.g., findByPartNameContainingIgnoreCase). Assumption: Indices are correctly applied to the part_name and category columns in MySQL to ensure efficient lookups.
