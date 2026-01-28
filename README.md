# Smart Expense Insights System (SEIS)

Smart Expense Insights System (SEIS) is a backend-focused expense management and insights application built using **Java, Spring Boot, and MySQL**.  
The application is **containerized using Docker**, orchestrated via **Docker Compose**, and **deployed on AWS EC2**.

This project demonstrates real-world backend development skills, including REST API design, authentication, database persistence, containerization, and cloud deployment.

---

## 🚀 Features

- User registration and authentication (Basic Auth)
- Secure password storage (encrypted)
- Expense creation, retrieval, and aggregation
- User-wise expense tracking
- Health check endpoint (`/health`)
- Environment-based configuration (`dev` & `prod`)
- Fully containerized backend with persistent database storage

---

## 🛠️ PROJECT OVERVIEW:

- **Spring Boot** handles API requests
- **Spring Data JPA** manages database interactions
- **Hibernate** maps Java entities to database tables
- **MySQL** runs as a Docker container
- **Docker Compose** manages multi-container setup
- **AWS EC2** hosts the application

---

## 🏗️ Project Structure
```yaml
📦 com.potato.seis
├── 📂 config               # Spring Security & application configuration
├── 📂 controller           # REST API controllers (request handling)
├── 📂 entity               # JPA entity classes (User, Expense, etc.)
├── 📂 repository           # JPA repositories for database access
├── 📂 service              # Business logic and service layer
├── 📂 dto                  # Request/Response DTOs
├── 📂 util                 # Utility/helper classes
└── 📄 SeisApplication.java # Main Spring Boot application entry point
```
---

## 🧰 Tech Stack

### Backend
- Java 17
- Spring Boot 3.x
- Spring Data JPA
- Spring Security
- Hibernate
- Maven

### Database
- MySQL 8.0

### DevOps / Deployment
- Docker
- Docker Compose
- AWS EC2 (Amazon Linux)
- SSH / SCP

| Layer            | Technology |
|------------------|------------|
| Language         | Java 17 |
| Framework        | Spring Boot |
| Security         | Spring Security (Basic Auth) |
| Database         | MySQL |
| ORM              | Spring Data JPA, Hibernate |
| Containerization | Docker, Docker Compose |
| Cloud            | AWS EC2 |
| Build Tool       | Maven |

---

## ⚙️ Configuration

### Profiles
- `dev` → Local development
- `prod` → Production (EC2)

Active profile is controlled using: SPRING_PROFILES_ACTIVE=prod

---

## 🐳 Docker Implementation

### Dockerfile

- Uses **Java 17 JRE**
- Copies the Spring Boot JAR
- Runs the app using `java -jar`

```dockerfile
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY SEIS-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["java","-jar","app.jar"]
```
---
## ☁️ AWS EC2 Implementation

The application is deployed on **AWS EC2** using Docker for container orchestration.

### Infrastructure Details

- **EC2 Instance**: Amazon Linux 2
- **Compute Type**: Free-tier eligible instance
- **Security Group**:
  - Port **22** – SSH access
  - Port **8080** – Spring Boot application
  - Port **3306** – MySQL (internal container access)

### Deployment Steps

- Created an EC2 instance and connected via SSH
- Installed **Docker** and **Docker Compose**
- Copied the following files to EC2:
  - `Dockerfile`
  - `docker-compose.yml`
  - Application JAR file
- Built and started containers using Docker Compose

```bash
docker compose up -d --build
```

## 🔌 API Endpoints

### Authentication
- Uses **Basic Authentication**
- Username and password are required in request headers

### User APIs
| Method | Endpoint | Description |
|------|---------|------------|
| POST | `/users/register` | Register a new user |

### Expense APIs
| Method | Endpoint | Description |
|------|---------|------------|
| POST | `/expenses` | Add a new expense |
| GET | `/expenses` | Get all expenses for logged-in user |
| GET | `/expenses/total` | Get total expense amount |

### Health Check
| Method | Endpoint |
|------|---------|
| GET | `/health` |

## ▶️ Run Locally

### Prerequisites
- Java 17
- Maven
- Docker & Docker Compose

### Steps
```bash
git clone https://github.com/your-username/seis.git
cd seis
mvn clean package
docker compose up --build
```







## 👨‍💻 Author

Built by **Tushar Swarnkar** as a hands-on backend & DevOps learning project  
focused on real-world deployment, containerization, and cloud hosting.
