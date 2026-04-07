# 💸 Money Transfer REST API (Java + Javalin)

A simple, standalone REST API for transferring money between accounts.  
Built using **Java + Javalin**, with an **in-memory datastore**.

---

## 🚀 Features

- Create account
- Get all accounts
- Get account by ID
- Transfer money between accounts
- Input validation (amount precision, required fields, etc.)
- Proper error handling (HTTP status codes)
- Thread-safe operations

---

## 🏗️ Tech Stack

- Java 17+
- Javalin (lightweight web framework)
- Maven (build tool)
- JUnit 5 (testing)
- OkHttp (API testing)

---

## 📁 Project Structure
org.example
├── Main.java
├── service/
│ ├── BankingApplication.java # API layer (Javalin setup)
│ ├── BankService.java # Business logic
│ ├── ApiException.java # Custom exception
│
├── model/
│ ├── Account.java
│ ├── CreateAccountRequest.java
│ ├── TransferRequest.java
│ ├── TransferResult.java
│ ├── ErrorResponse.java
│
└── test/
└── BankingApplicationTest.java

