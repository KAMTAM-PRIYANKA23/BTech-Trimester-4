<div align="center">

# Event and Room Occupancy Management System

**Full-Stack Development · Database Engineering · Distributed Backend Services**

![React](https://img.shields.io/badge/React-20232A?style=for-the-badge&logo=react)
![Node.js](https://img.shields.io/badge/Node.js-339933?style=for-the-badge&logo=nodedotjs)
![Express](https://img.shields.io/badge/Express-000000?style=for-the-badge&logo=express)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql)

[Portfolio](../../../README.md) • [DBSE-DBD](../../README.md) • [Projects](../README.md)

</div>

---

## 📖 Overview

A campus management application designed to prevent room scheduling conflicts and centralize event registrations, room bookings and occupancy information.

**Team:** J. Geya Reddy and Kamtam Priyanka.

## ✨ Application Features

| Student Portal | Administrator Portal |
|---|---|
| Browse and search events | Manage rooms and events |
| Register for events | Assign rooms and validate schedules |
| Check room availability | Monitor bookings and registrations |
| View personal registrations | Track room occupancy |
| Manage profile information | View administrative statistics |

## 🏗️ System Architecture

### Conventional Backend

```mermaid
flowchart LR
    A[React Client] --> B[Express REST API]
    B --> C[Controllers]
    C --> D[Models and SQL]
    D --> E[(MySQL)]
```

### Distributed Backend Components

```mermaid
flowchart TD
    A[React Client] --> B[API Gateway]
    B --> C[User Service]
    B --> D[Event Service]
    B --> E[Admin Service]
    C --> F[(Database Layer)]
    D --> F
    E --> F
```

Both backend approaches are present in the repository. The distributed diagram represents component organization, not verified end-to-end integration.

## 🗄️ Database Engineering

| Table | Responsibility |
|---|---|
| users | Account and role information |
| rooms | Room capacity and availability |
| events | Event scheduling information |
| registrations | Student participation |
| room_schedules | Room allocation and conflict checking |
| bookings | Booking records and history |
| occupancy_records | Recorded room utilization |

The original project documentation describes room_schedules as the authoritative scheduling record and bookings as the booking audit trail, with coordinated transactional updates.

[Database Schema](./database/schema.sql) · [Seed Data](./database/seed.sql)

## 🔌 REST API Modules

| Method | Endpoint | Purpose |
|---|---|---|
| POST | /api/auth/login | Authenticate users |
| GET | /api/rooms/available | Check room availability |
| GET | /api/events | Retrieve events |
| PUT | /api/events/:id/assign-room | Assign a room |
| POST | /api/registrations | Register for an event |
| GET | /api/bookings | Retrieve bookings |
| GET | /api/occupancy | Retrieve occupancy records |
| GET | /api/health | Check backend availability |

These endpoints are documented for the conventional backend. Protected operations require appropriate authorization.

## 📂 Source Code Navigation

| Component | Explore |
|---|---|
| React Frontend | [client](./client/) |
| Express Backend | [server](./server/) |
| API Gateway | [gateway](./microservices/gateway/) |
| User Service | [user-service](./microservices/user-service/) |
| Event Service | [event-service](./microservices/event-service/) |
| Admin Service | [admin-service](./microservices/admin-service/) |
| Database | [database](./database/) |
| API Testing | [Postman Collection](./postman/Event-Room-Management.postman_collection.json) |

## ▶️ Getting Started

Requires Node.js, npm and MySQL 8.

Review the database scripts before importing them into a dedicated local database. Configure server/.env using the [.env.example](./.env.example) template and your own credentials.

**Backend terminal — from project root:**

```bash
cd server
npm ci
npm run dev
```

**Frontend terminal — from project root:**

```bash
cd client
npm ci
npm run dev
```

Expected frontend address: http://localhost:5173

[Original Application Documentation](./README.md) contains additional setup and API details. Avoid its force-stop and socket-deletion troubleshooting commands.

Use seeded demo accounts only in an isolated local environment. Never publish real credentials.

## 📑 Academic Documentation

[Abstract, Report, Poster and Project Reviews](./Documentation/)

## 📌 Project Status

- Application source and database scripts are available.
- Conventional and distributed backend components are preserved.
- Runtime integration, security and scalability have not been independently tested.
- Generated dependencies and private environment files are excluded.

---

[← Projects](../README.md) • [DBSE-DBD](../../README.md)
