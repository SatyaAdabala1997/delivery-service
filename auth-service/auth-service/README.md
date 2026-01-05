# Auth Service

## Overview
This microservice handles **authentication** for the Courier Service project.  
It is responsible for generating **access tokens** using OAuth2, which are validated by the **API Gateway** before routing requests to the Courier Service.

For assignment purposes, a **static client ID and client secret** are used.

---

## Features

- Generate OAuth2 access tokens
- Validate static client credentials
- Secure API requests for Courier Service

---

## Configuration

The following credentials are used for token generation:

- **Client ID:** `courier-client`
- **Client Secret:** `courier-secret`
- **Grant Type:** `client_credentials`

> These credentials are stored in `application.properties` for simplicity.

---

## API Endpoints

### 1. Generate Access Token

- **Method:** POST
- **URL:** `http://localhost:8080/oauth/token`
- **Headers:**
```http
Content-Type: application/x-www-form-urlencoded
Authorization: Basic base64(client_id:client_secret)
