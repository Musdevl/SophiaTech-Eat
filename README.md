# 🍽️ SophiaTech Eat — Team C

> A food ordering platform for campus restaurants, with full restaurant management, dish customization, smart filtering, and order tracking.

---

## 📋 Table of Contents

- [Overview](#overview)
- [Architecture](#architecture)
- [Tech Stack](#tech-stack)
- [Prerequisites](#prerequisites)
- [Getting Started](#getting-started)
- [Project Structure](#project-structure)
- [Testing](#testing)
- [Contributors](#contributors)
- [License](#license)

---

## Overview

**SophiaTech Eat** is a full-stack food ordering application. Customers can browse campus restaurants, filter by cooking type, price range, establishment type or availability, customize dishes with toppings, place orders, and pay online. Restaurant managers can create and manage their restaurant, dishes, and schedules through a dedicated management interface.

The backend exposes a documented REST API (Swagger UI included), and the frontend is an Angular SPA communicating with it.

---

## Architecture

```
┌──────────────────────┐         ┌──────────────────────────┐
│   Angular Frontend   │◀───────▶│     Java Backend         │
│      :4200           │  HTTP   │  Javalin + Maven  :8080  │
└──────────────────────┘         └──────────┬───────────────┘
                                            │
                               ┌────────────┼────────────┐
                               ▼            ▼            ▼
                          Repositories  Services     Facades
                          (in-memory)  (business    (simplified
                                        logic)       interface)
```

---

## Tech Stack

| Layer | Technology |
|---|---|
| Frontend | Angular 19, TypeScript, SCSS |
| Backend | Java 21, Maven, Javalin |
| API Docs | Swagger UI (`/swagger`) |
| Testing (backend) | JUnit, Cucumber BDD |
| Testing (API) | Python 3 + requests |
| Testing (frontend) | Jasmine |

---

## Prerequisites

- Java 21
- Maven
- Node.js & npm
- Python 3

---

## Getting Started

### Backend

**1. Set up the Python virtual environment (for API tests):**

```bash
python3 -m venv venv/
source venv/bin/activate
pip install requests
```

**2. Run the backend:**

```bash
cd backend
mvn clean compile exec:java
```

**3. Run backend tests:**

```bash
cd backend
mvn clean test
```

**4. Run API tests:**

```bash
python3 src/test/scripts/api_test.py
```

Optional flags:

| Flag | Description |
|---|---|
| `-v` | Verbose — follow execution flow |
| `--verbose-all` | Verbose + show all parameters passed to calls |

Example:

```bash
mvn clean compile exec:java -Dexec.args="--verbose-all"
```

The Swagger UI is available at: [http://localhost:8080/swagger](http://localhost:8080/swagger)

---

### Frontend

```bash
cd frontend
npm install
npm start
```

The app will be available at: [http://localhost:4200](http://localhost:4200)

---

## Project Structure

### Backend (`backend/src/main/java/`)

The backend is organized by level of abstraction:

```
├── entities/       # Business objects (Customer, Dish, Order, Restaurant, Schedule...)
├── repositories/   # In-memory data persistence
├── services/       # Core business logic
├── facades/        # Simplified interface to services (OrderFacade, RestaurantFacade)
├── api/            # REST routers, DTOs, serializers, Swagger handler
├── utils/          # Factories and helpers
└── exception/      # Domain-specific exceptions
```

### Frontend (`frontend/src/app/`)

```
├── pages/          # Routed pages (home, restaurant, dish, cart, payment, management)
├── components/     # Reusable UI components (navbar, popups, forms, filters)
├── services/       # Angular services (restaurants, orders, dishes, suggestions...)
└── models/         # TypeScript interfaces and enums
```

---

## Testing

### Backend unit tests (JUnit)

```bash
cd backend
mvn clean test
```

Covers: `CustomerService`, `DishService`, `OrderService`, `PaymentService`, `RestaurantService`, `ScheduleService`, and entity-level tests.

### BDD tests (Cucumber)

Feature files are located in `backend/src/test/resources/features/`:

| Feature | Description |
|---|---|
| `browse_restaurants` | Customer browses and filters restaurants |
| `place_order` | Customer places and pays for an order |
| `manage_dishes` | Restaurant manager creates and edits dishes |
| `manage_schedule` | Restaurant manager configures opening schedules |

### API tests (Python)

```bash
python3 backend/src/test/scripts/api_test.py
```

### Frontend unit tests (Jasmine)

```bash
cd frontend
npm test
```

---

## Contributors

| Pseudo |
|---|
| MkDriss | 
| Musdevl | 
| Majurax | 
| Deyann |

---

## License

This project is licensed under the terms of the [LICENSE](./LICENSE) file included in this repository.