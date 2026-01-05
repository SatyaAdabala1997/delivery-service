# Courier Service

## Overview
This project implements a **Courier Service** addressing two main problems:

1. Calculating **delivery costs** based on package weight, distance, and offers.
2. Estimating **shipment times** using multiple vehicles with weight and speed constraints.

The system is designed with **extensibility and scalability** in mind, allowing easy addition of new offer codes and future enhancements.

---

## Architecture

The project is implemented using **Spring Boot** and follows a **microservice architecture**:

1. **Auth Service**
    - Handles authentication and access token generation.
    - Uses a static client ID and client secret for OAuth2 token generation (for assignment purposes).

2. **Courier Service**
    - Main service handling delivery cost calculation, shipment time estimation, and offer management.

3. **API Gateway**
    - Validates access tokens and routes requests to the courier service.

All APIs are secured and require a valid access token.

---

## Database Setup

1. Install **MySQL** and create the database:

2.Run the SQL script located at:

db/mysql.sql


