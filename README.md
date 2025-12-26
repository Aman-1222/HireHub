# 🚀 HireHub – Job Listing & Search Platform

HireHub is a **Spring Boot + MongoDB Atlas** backend application that allows users to **create job postings** and **search jobs using full-text search**.  
The search functionality is implemented using a **custom MongoDB aggregation pipeline** with **MongoDB Atlas Search**.

All REST APIs are documented using **Swagger (OpenAPI 3)**.

---

## 🧰 Tech Stack

- **Java 21**
- **Spring Boot 3**
- **Spring Data MongoDB**
- **MongoDB Atlas**
- **MongoDB Atlas Search**
- **Swagger UI (springdoc-openapi)**
- **Maven**

---

## ✨ Features

- Create job postings
- Fetch all job posts
- Full-text keyword search across:
  - Job profile
  - Job description
  - Skills (`techs`)
- Search implementation:
  - MongoDB **Aggregation Pipeline**
  - Atlas Search `$search` stage
  - Sorted by experience
  - Limited to top 5 results
- Interactive API documentation using Swagger UI
- Secure configuration using environment variables

---

## 📑 Swagger API Documentation

After running the application, open:  
[Swagger UI](http://localhost:8080/swagger-ui/index.html)

Swagger UI provides:
- Interactive API testing
- Request & response schemas
- API descriptions

---

### Configuration
#### `application.properties`
```properties
spring.application.name=HireHub
spring.data.mongodb.uri=${MONGO_URI}
spring.data.mongodb.database=${MONGO_DB}
```


