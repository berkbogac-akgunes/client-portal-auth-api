# Client Portal – Authentication API

A production-style authentication API built with Spring Boot and PostgreSQL.

This backend service provides secure user registration and login functionality for a React-based client portal application.

## Tech Stack

Java 17

Spring Boot 3

Spring Data JPA

Spring Security (custom configuration)

PostgreSQL

BCrypt password hashing

Jakarta Bean Validation

## Project Structure

Layered architecture:

Controller Layer – REST endpoints

Service Layer – Business logic and authentication flow

Repository Layer – Data access via JPA

DTO Layer – Request/response abstraction

Global Exception Handler – Centralized error management

Validation Layer – Request validation before business logic

## Security Implementation

Passwords stored using BCrypt hashing

Custom SecurityFilterChain configuration

Public authentication endpoints (/api/auth/**)

Proper HTTP status handling:

  400 – Validation errors

  401 – Invalid credentials

  409 – Email already exists

Centralized JSON error responses

## Features

User registration with unique email validation

Secure password hashing

Credential-based login

Input validation using Bean Validation

Centralized exception handling

PostgreSQL persistence

## API Endpoints

POST /api/auth/register
Registers a new user.

POST /api/auth/login
Authenticates user credentials.

## Future Improvements

JWT-based authentication

Role-based authorization

Docker containerization

Cloud deployment
