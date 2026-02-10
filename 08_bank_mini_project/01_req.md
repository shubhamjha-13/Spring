# Lab: Master CRUD Operations by Building a Bank Customer API

## Project Overview
**Your Manager Says:**
Our bank's IT team needs a simple **Customer Management Service** to maintain customer records. This is an internal API that other systems (like loan processing and account management) will call. As the backend developer, you are assigned to build a **CRUD API** for customer details using **Spring Boot**, **Spring Data JPA**, and an **H2 in-memory database**.

**Your Deliverable:** A set of REST endpoints that support Create, Read, Update, and Delete operations for customers.

---

## Requirements

### 1. Create a `Customer` Entity
**Package:** `com.bank.app`

The entity should have the following fields:
* **id**: `Long` (Primary key, auto-generated)
* **firstName**: `String`
* **lastName**: `String`
* **email**: `String` (Unique)
* **phoneNumber**: `String`

### 2. Create a Spring Data JPA Repository
**Name:** `CustomerRepository`
* It should extend `JpaRepository<Customer, Long>` to provide CRUD operations.

### 3. Implement a Service Layer
**Class Name:** `CustomerService`

Provide methods for the following logic:
* **Create a customer:** `createCustomer`
* **Retrieve all customers:** `getAllCustomers`
* **Retrieve a customer by ID:** `getCustomerById`
* **Update a customer:** `updateCustomer`
* **Delete a customer:** `deleteCustomer`

### 4. Create a REST Controller
**Class Name:** `CustomerController`  
**Base Path:** `/api/customers`

| HTTP Method | Endpoint | Description |
| :--- | :--- | :--- |
| **POST** | `/api/customers` | Accepts a JSON request to create a new customer and returns the created customer. |
| **GET** | `/api/customers` | Returns a list of all customers. |
| **GET** | `/api/customers/{id}` | Returns a single customer by ID. |
| **PUT** | `/api/customers/{id}` | Updates an existing customer's details and returns the updated customer. |
| **DELETE** | `/api/customers/{id}` | Deletes a customer and returns a confirmation message. |