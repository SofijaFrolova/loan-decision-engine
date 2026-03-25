# Maximum Loan Decision Engine

## Overview

This project is a loan decision engine that evaluates a loan application and returns:

- approval decision
- maximum approved loan amount
- adjusted loan period if no suitable loan amount is found

## Tech Stack

### Backend
- Java 17
- Spring Boot
- Maven
- Spring Validation
- OpenAPI / Swagger
- JUnit 5

### Frontend
- React
- JavaScript

## Architecture

The project is split into two main services:

### LoanDecisionService

This service contains the core business logic of the application. 
It validates loan constraints, calculates the maximum approved loan amount based on the applicant’s credit modifier and requested period, 
adapts the loan period if no suitable loan amount is found, and returns the final loan decision.

### ApplicantRegisterService

Provides applicant profile data based on personal code, including debt status and credit modifier.  
Uses a mocked in-memory registry and throws an exception for unknown codes.

Formulas used:

```text
creditScore = (creditModifier / loanAmount) * loanPeriod
maxLoanAmount = creditModifier * loanPeriod
minRequiredPeriod = ceil(loanAmount / creditModifier)
```
---
## How to Run

### Prerequisites

Make sure you have installed:

- Java 17+
- Maven
- Node.js
- npm

### Run Backend

Navigate to the backend folder:
```bash
cd backend
```

Build and run the application:
```bash
mvn clean install
mvn spring-boot:run
```

The backend will start at:

`http://localhost:8080`


Swagger UI (API documentation):

`http://localhost:8080/swagger-ui/index.html`

### Run Frontend

Navigate to the frontend folder:
```bash
cd frontend
```

Install dependencies:
```bash
npm install
```

Start the application:
```bash
npm start
```

The frontend will be available at:

`http://localhost:3000`

---
## Improvement Suggestion

- Add authentication to verify that the correct user is requesting the loan.
- Include a service for calculating repayment schedules, such as equal installment payments.