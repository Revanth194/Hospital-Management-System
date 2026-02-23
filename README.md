# 🏥 Hospital Management System (HMS)

A **Hospital Management System** built using **Spring Boot** to efficiently manage hospital operations such as doctor registration, patient records, and visit scheduling.  
This project provides RESTful APIs for managing and tracking healthcare workflows in a modular and scalable way.

---

## 📘 Project Overview
The **Hospital Management System** simplifies and automates hospital processes, including patient management, doctor assignments, and visit tracking.  
It ensures accurate record keeping, improved patient care, and efficient hospital operations through modern backend technologies.

---

## 🧭 Table of Contents
- [Features](#features)
- [Technologies Used](#technologies-used)
- [Prerequisites](#prerequisites)
- [Installation and Setup](#installation-and-setup)
- [Configuration](#configuration)
- [Running the Application](#running-the-application)
- [API Documentation](#api-documentation)
- [Project Structure](#project-structure)
- [Security](#security)
- [Testing](#testing)
- [Sample API Usage](#sample-api-usage)
- [Future Enhancements](#future-enhancements)
- [Contributors](#contributors)
- [License](#license)

---

## 🚀 Features
✅ **Doctor Management** – Add, view, update, and delete doctor records  
✅ **Patient Management** – Manage patient profiles and details  
✅ **Visit Management** – Schedule and track visits between doctors and patients  
✅ **Data Validation** – Automatic validation using Spring Validation  
✅ **Exception Handling** – Centralized error handling for consistent API responses  
✅ **Logging** – Configured application-level logging for better debugging  
✅ **Swagger Documentation** – Interactive API documentation via Swagger UI  
✅ **Modular Design** – Separate layers for controller, service, and repository  

---

## 🛠️ Technologies Used
- **Java 17**
- **Spring Boot 3.2.2**
- **Spring Data JPA**
- **MySQL**
- **MapStruct**
- **Lombok**
- **SpringDoc OpenAPI / Swagger UI**
- **Maven**

---

## ⚙️ Prerequisites
Ensure you have the following installed:
- [Java Development Kit (JDK) 17](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html)
- [Apache Maven](https://maven.apache.org/)
- [MySQL Server](https://dev.mysql.com/downloads/mysql/)

---

## 💻 Installation and Setup

### 1️⃣ Clone the Repository
```bash
git clone https://github.com/Revanth194/Hospital-Management-System.git
cd Hospital-Management-System
```

### 2️⃣ Database Setup
- Start your **MySQL server**.  
- Create a database named `hms` (if not auto-created).  
  ```sql
  CREATE DATABASE hms;
  ```

---

## ⚙️ Configuration
Edit the file `src/main/resources/application.properties` as needed.

```properties
server.port=8083
spring.datasource.url=jdbc:mysql://localhost:3306/hms
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

## ▶️ Running the Application

### Option 1 – Using Maven
```bash
./mvnw spring-boot:run
```

### Option 2 – Build JAR and Run
```bash
./mvnw clean package
java -jar target/hms-0.0.1-SNAPSHOT.jar
```

Once started, open your browser and go to:  
🔗 **http://localhost:8083**

---

## 📖 API Documentation
The project integrates **Swagger UI** for exploring and testing APIs interactively.

🔗 **Swagger URL:** [http://localhost:8083/swagger-ui/index.html](http://localhost:8083/swagger-ui/index.html)

### Main API Endpoints
| Resource | Endpoint | Description |
|-----------|-----------|-------------|
| Doctors | `/doctors` | Manage doctor records |
| Patients | `/patients` | Manage patient data |
| Visits | `/visits` | Manage appointments between patients and doctors |

---

## 🧩 Project Structure
```
src/main/java/com/codegnan/
├── controller/       # REST Controllers
├── dto/              # Data Transfer Objects
├── entity/           # JPA Entities
├── exceptions/       # Custom Exception Classes
├── mapper/           # MapStruct Mappers
├── repo/             # Repositories for DB Operations
└── service/          # Business Logic Layer
```

---

## 🔐 Security
- Designed to integrate **Spring Security** for authentication and authorization.  
- Can be extended for:
  - **Role-based access control (Admin, Doctor, Receptionist)**  
  - **JWT-based token authentication**
  - **Encrypted password storage (BCrypt)**  

---

## 🧪 Testing
This project supports both **unit testing** and **integration testing** using:
- **JUnit 5**
- **Mockito**

Run all tests with:
```bash
./mvnw test
```

---

## 📡 Sample API Usage

### ➕ Add a Doctor
**POST** `/doctors`
```json
{
  "name": "Dr. John Smith",
  "specialization": "Cardiology",
  "email": "john.smith@hospital.com"
}
```

### ➕ Add a Patient
**POST** `/patients`
```json
{
  "name": "Alice Johnson",
  "age": 32,
  "gender": "Female",
  "contactNumber": "9876543210"
}
```

### ➕ Create a Visit
**POST** `/visits`
```json
{
  "doctorId": 1,
  "patientId": 2,
  "visitDate": "2026-02-23",
  "notes": "Routine check-up"
}
```

---

## 🔮 Future Enhancements
- 🔑 JWT-based Authentication & Role Management  
- 📆 Appointment Scheduling System  
- 💳 Billing and Payment Module  
- 📧 Email and SMS Notifications  
- 🌐 Frontend using React or Angular  
- 🐳 Docker & Cloud Deployment (AWS / Azure)  

---

## 👨‍💻 Contributors
| Name | Role | GitHub |
|------|------|--------|
| **Revanth Kumar** | Developer | [@Revanth194](https://github.com/Revanth194) |
| **Team Codegnan** | Mentors / Support | — |

---

## 📜 License
This project is licensed under the **MIT License**.  
You are free to use, modify, and distribute this project with attribution.

---

⭐ **If you found this project helpful, please give it a star!**  
👉 [https://github.com/Revanth194/Hospital-Management-System](https://github.com/Revanth194/Hospital-Management-System)
