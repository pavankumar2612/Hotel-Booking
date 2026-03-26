# Hotel Booking Platform

A full-stack hotel booking application built for the HCL Hackathon. Discover and book hotels across India with features like search, promotions, loyalty points, and real-time availability.

![Hotel Booking](https://images.unsplash.com/photo-1566073771259-6a8506099945?ixlib=rb-4.0.3&auto=format&fit=crop&w=1600&q=80)

---

## Table of Contents

- [Features](#features)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Getting Started](#getting-started)
- [Running with Docker](#running-with-docker)
- [Running Locally](#running-locally)
- [API Reference](#api-reference)
- [Environment Variables](#environment-variables)
- [License](#license)

---

## Features

### User Features
- **Hotel Search** – Search hotels by city with max price filter
- **Hotel Details** – View hotel info, amenities, room categories, and pricing
- **Room Availability** – Check real-time availability by check-in/check-out dates
- **Secure Booking** – JWT-authenticated booking flow with guest count and promo codes
- **Promotions** – Apply promo codes (percentage or fixed discount) at checkout
- **Loyalty Program** – Earn loyalty points and tier status (displayed in profile)
- **My Bookings** – View all bookings with rebook and cancellation options
- **Dashboard** – User dashboard with quick access to search and bookings
- **Responsive UI** – Modern, mobile-friendly design with Tailwind CSS and Framer Motion

### Technical Features
- JWT-based authentication
- Role-based access (protected routes)
- Discount strategy pattern (Percentage, Fixed, Loyalty)
- Email notifications (configurable)
- Docker Compose for full-stack deployment
- MySQL with JPA/Hibernate
- Seeded sample data (hotels, rooms, amenities, promotions)

---

## Tech Stack

| Layer | Technology |
|-------|------------|
| **Frontend** | React 19, Vite 8, Tailwind CSS 4, Framer Motion, React Router 7, Axios, Lucide React |
| **Backend** | Spring Boot 3.2, Java 21, Spring Security, JWT (jjwt 0.12.5), Spring Data JPA |
| **Database** | MySQL 8.0 |
| **Auth** | JWT (Bearer tokens), Spring Security |
| **Deployment** | Docker, Docker Compose, Nginx |

---

## Project Structure

```
Hackathon_HCL/
├── frontend/                 # React + Vite app
│   ├── src/
│   │   ├── api/              # API clients (auth, hotel, booking, promotion)
│   │   ├── components/       # Reusable UI components
│   │   ├── context/          # AuthContext, BookingContext
│   │   ├── layouts/          # AuthLayout
│   │   ├── pages/            # Route pages
│   │   └── main.jsx
│   ├── Dockerfile
│   ├── nginx.conf
│   └── package.json
├── backend/                  # Spring Boot app
│   ├── src/main/java/com/lpu/backend/
│   │   ├── config/           # SecurityConfig, DataSeeder
│   │   ├── controller/       # REST controllers
│   │   ├── dto/
│   │   ├── entity/
│   │   ├── model/
│   │   ├── repository/
│   │   ├── security/         # JWT filter, JwtUtil, CustomUserDetails
│   │   └── service/          # Business logic, discount strategies
│   ├── Dockerfile
│   └── pom.xml
├── docker-compose.yml
├── .env.example
└── README.md
```

---

## Prerequisites

- **Node.js** 20+ (for frontend)
- **Java** 21 (for backend)
- **Maven** 3.9+ (for backend)
- **MySQL** 8.0 (or use Docker)
- **Docker & Docker Compose** (optional, for containerized setup)

---

## Getting Started

### Option 1: Run with Docker (Recommended)

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd Hackathon_HCL
   ```

2. **Configure environment**
   ```bash
   cp .env.example .env
   # Edit .env with your MySQL credentials (see Environment Variables)
   ```

3. **Start all services**
   ```bash
   docker-compose up --build
   ```

4. **Access the app**
   - Frontend: http://localhost:3000
   - Backend API: http://localhost:8080
   - MySQL: localhost:3307 (port 3307 to avoid conflicts)

---

### Option 2: Run Locally

#### Backend

1. **Start MySQL** (ensure it's running on port 3306 or 3307)

2. **Configure `.env`** in project root:
   ```
   DB_HOST=localhost
   DB_NAME=hackathon_db
   DB_USERNAME=your_username
   DB_PASSWORD=your_password
   MYSQL_ROOT_PASSWORD=your_root_password
   ```

3. **Run the backend**
   ```bash
   cd backend
   mvn spring-boot:run
   ```
   Backend runs at http://localhost:8080

#### Frontend

1. **Install dependencies**
   ```bash
   cd frontend
   npm install
   ```

2. **Start dev server**
   ```bash
   npm run dev
   ```
   Frontend runs at http://localhost:5173 (Vite dev server proxies `/api` to backend)

3. **Build for production**
   ```bash
   npm run build
   npm run preview
   ```

---

## Running with Docker

| Service | Port | Description |
|---------|------|-------------|
| **frontend** | 3000 | Nginx serving React build, proxies `/api` to backend |
| **backend** | 8080 | Spring Boot REST API |
| **mysql** | 3307 | MySQL 8.0 (mapped from container 3306) |

```bash
# Build and start
docker-compose up --build

# Run in background
docker-compose up -d

# View logs
docker-compose logs -f

# Stop
docker-compose down
```

---

## API Reference

### Authentication
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/register` | Register new user |
| POST | `/api/auth/login` | Login, returns JWT |
| GET | `/api/auth/me` | Get current user (requires Bearer token) |

### Hotels
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/hotels/search?city=&maxPrice=` | Search hotels |
| GET | `/api/hotels/{id}` | Get hotel by ID |

### Rooms
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/hotels/{hotelId}/rooms` | List rooms for hotel |
| GET | `/api/hotels/{hotelId}/rooms/available?checkIn=&checkOut=` | Get available rooms |
| GET | `/api/rooms/{roomId}/availability?checkIn=&checkOut=` | Check room availability |

### Bookings
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/bookings` | Create booking (auth required) |
| GET | `/api/bookings` | Get user's bookings (auth required) |
| GET | `/api/bookings/{id}` | Get booking by ID (auth required) |
| PATCH | `/api/bookings/{id}/cancel` | Cancel booking (auth required) |

### Promotions
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/promotions` | List active promotions |
| GET | `/api/promotions/validate?code=&amount=` | Validate promo code |

### Amenities
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/amenities` | List amenities |

---

## Routes (Frontend)

| Path | Component | Auth Required |
|------|-----------|---------------|
| `/` | HomePage | No |
| `/login` | LoginPage | No |
| `/register` | SignupPage | No |
| `/search` | SearchPage | No |
| `/hotels/:id` | HotelDetailPage | No |
| `/hotels/:hotelId/book` | BookingPage | Yes |
| `/bookings/:id/confirm` | BookingConfirmationPage | Yes |
| `/profile` | ProfilePage (My Bookings) | Yes |
| `/dashboard` | Dashboard | Yes |

---

## Environment Variables

### Root `.env` (used by docker-compose and backend)

| Variable | Description | Example |
|----------|-------------|---------|
| `DB_HOST` | MySQL host | `mysql` (Docker) or `localhost` |
| `DB_NAME` | Database name | `hackathon_db` |
| `DB_USERNAME` | Database user | `root` or custom |
| `DB_PASSWORD` | Database password | your_password |
| `MYSQL_ROOT_PASSWORD` | MySQL root password | your_root_password |

### Backend (application.properties)

- Data source: Uses env vars above
- JWT: `jwt.secret` (optional, has default for dev)
- Mail: Configure `spring.mail.*` for email (e.g. booking confirmations)

---

## Sample Data (Seeded on First Run)

- **Amenities**: WiFi, Pool, Spa, Gym, Restaurant, AC, TV, Mini Bar, Sea View, Balcony
- **Promotions**: `WELCOME10` (10% off), `SAVE500` (₹500 off), `SUMMER20` (20% off)
- **Hotels**: Sample hotels in Goa, Mumbai, Delhi, Bengaluru with rooms and pricing

---

## License

This project was built for the HCL Hackathon.
