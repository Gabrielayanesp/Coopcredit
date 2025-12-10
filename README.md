# CoopCredit - Credit Application Service

Backend microservice to manage credit applications and affiliates, implemented with **Hexagonal Architecture**, **Spring Boot 3**, and **JWT Security**.

## 🚀 Technologies

* **Java 17**
* **Spring Boot 3.2.5** (Web, Data JPA, Security, Actuator)
* **MySQL 8** (Persistence)
* **JWT (JSON Web Tokens)** (Stateless Authentication)
* **Lombok & MapStruct** (Productivity)
* **Docker Compose** (DB Infrastructure)
* * **Maven** (Dependency Management)

## 🏛️ Architecture

The project strictly follows **Hexagonal Architecture (Ports & Adapters)**:
* `domain`: Pure business logic (Entities and Ports). No framework dependencies.
* `application`: Use cases that orchestrate the flow.
* `infrastructure`: Input adapters (REST Controllers) and output adapters (JPA Repositories, HTTP Clients).

---

## 🛠️ Installation & Contribution

If you want to contribute or run this project on your local machine, follow these steps:

### 1. Clone the Repository
Open your terminal and run the following command to download the code:
```bash
git clone < https://github.com/Gabrielayanesp/Coopcredit.git >
cd credit-application-service
```

## ⚙️ Configuration and Execution

## Open the Project
* Open IntelliJ IDEA (or your preferred IDE).

* Select File > Open.

* Navigate to the folder where you cloned the project and select it.

* Wait for Maven to download the dependencies.
### 1. Database
The project requires MySQL running on port 3306.
```bash
docker-compose up -d
```

### 2. Run Application
``` Bash

# First, clean and install dependencies (skipping tests to avoid config errors)
./mvnw clean install -Dmaven.test.skip=true

# Then, run the application
./mvnw spring-boot:run
```

The application will start at http://localhost:8080. 
* Default Admin User: admin@coopcredit.com 
* Default Password: password

## 🧪 How to Test (Postman Flow)
### 1. Login (Get Token)

* POST /api/v1/auth/authenticate

* Body: {"email": "admin@coopcredit.com", "password": "password"}

### 2. Create Affiliate (Requires Header Authorization: Bearer <TOKEN>)

POST /api/v1/affiliates

Body:
``` Bash

JSON

{
  "name": "Cliente Test",
  "email": "cliente@test.com",
  "documentNumber": "12345",
  "salary": 5000000,
  "affiliationDate": "2023-01-01"
}
```
### Request Credit (Requires Token)

* POST /api/v1/credits

Body:
``` Bash

JSON

{
  "affiliateId": 1,
  "amount": 1000000,
  "termInMonths": 12
}
```
Note: The system includes an Internal Risk Mock that automatically approves requests to make testing easier.

## Project Structure (Java)
``` Bash
src/main/java/com/coopcredit/credit_application_service
│
├── 🟢 application (Business Logic - The "How")
│   └── usecases
│       ├── RegisterAffiliateUseCaseImpl.java
│       └── RequestCreditUseCaseImpl.java
│
├── 🟡 domain (The Heart - The "What")
│   ├── model
│   │   ├── Affiliate.java
│   │   ├── CreditApplication.java
│   │   └── RiskEvaluation.java
│   └── ports
│       ├── in (Input Ports / Use Case Interfaces)
│       │   ├── RegisterAffiliateUseCase.java
│       │   └── RequestCreditUseCase.java
│       └── out (Output Ports / Interfaces for DB and APIs)
│           ├── AffiliateRepositoryPort.java
│           ├── CreditApplicationRepositoryPort.java
│           └── RiskCentralPort.java
│
└── 🔴 infraestructure (Technical Details - Adapters and Config)
├── adapters
│   ├── input
│   │   └── rest (Controllers)
│   │       ├── AffiliateController.java
│   │       ├── AuthenticationController.java  <-- (Login/Register)
│   │       ├── CreditApplicationController.java
│   │       └── RiskMockController.java        <-- (The Mock that simulates the Bureau)
│   └── output
│       ├── external (Connection to external APIs)
│       │   └── RiskCentralAdapter.java
│       └── persistence (Database)
│           ├── AffiliatePersistenceAdapter.java
│           ├── CreditApplicationPersistenceAdapter.java
│           ├── entity
│           │   ├── AffiliateEntity.java
│           │   ├── CreditApplicationEntity.java
│           │   ├── RiskEvaluationEntity.java
│           │   └── UserEntity.java            <-- (Security)
│           ├── mapper
│           │   ├── AffiliatePersistenceMapper.java
│           │   └── CreditApplicationPersistenceMapper.java
│           └── repository (JPA)
│               ├── JpaAffiliateRepository.java
│               ├── JpaCreditApplicationRepository.java
│               └── JpaUserRepository.java
│
├── config (Spring and Security Configuration)
│   ├── ApplicationConfig.java
│   ├── SecurityConfig.java
│   └── jwt
│       ├── AuthenticationService.java
│       ├── JwtAuthenticationFilter.java
│       └── JwtService.java
│
└── web
└── dto (Data Transfer Objects - JSON)
├── auth
│   ├── AuthenticationRequest.java
│   ├── AuthenticationResponse.java
│   └── RegisterRequest.java
└── request
├── AffiliateRequest.java
└── CreditApplicationRequest.java
```


## 📂 Resources
``` bash
src/main/resources
│
├── application.properties  <-- DB and port configuration
└── (db/migration)          <-- (It stayed there, but in the end we used Hibernate ddl-auto)
```


