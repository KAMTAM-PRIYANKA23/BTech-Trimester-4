<div align="center">

# Event and Room Occupancy Management System

**Full-Stack Development | Database Engineering | Distributed Backend Services**

![React](https://img.shields.io/badge/React-20232A?style=for-the-badge&logo=react)
![Node.js](https://img.shields.io/badge/Node.js-339933?style=for-the-badge&logo=nodedotjs&logoColor=white)
![Express](https://img.shields.io/badge/Express.js-000000?style=for-the-badge&logo=express)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)

[Portfolio Home](../../../README.md) •
[DBSE-DBD](../../README.md) •
[Projects](../README.md)

</div>

---

## Overview

A full-stack academic application designed to organize campus events,
room bookings, student registrations and room occupancy records.

The project brings together relational database engineering,
frontend development, REST API design and distributed backend
development within a single application.

## Problem Statement

Managing events and shared rooms manually can lead to scheduling
conflicts, inconsistent records and difficulties tracking availability.

This project explores a centralized digital solution for managing
these activities through student and administrator interfaces.

## Application Features

| Module | Purpose |
|---|---|
| Authentication | User registration, login and access control |
| Event Management | Organizing and managing campus events |
| Room Management | Maintaining room information and availability |
| Booking Management | Managing room booking requests |
| Student Registration | Managing participation in events |
| Occupancy Management | Maintaining room occupancy records |
| Administration | Managing application records through an admin interface |

## System Architecture

The repository contains two backend approaches: a conventional
Express application and a distributed service implementation.

### Conventional Backend

    +----------------------------------+
    |          React Frontend          |
    |    Student and Admin Portals     |
    +----------------+-----------------+
                     |
                  REST API
                     |
    +----------------v-----------------+
    |        Express.js Backend        |
    |                                  |
    | Authentication | Events | Rooms  |
    | Bookings | Registration          |
    | Occupancy Management             |
    +----------------+-----------------+
                     |
    +----------------v-----------------+
    |          MySQL Database          |
    +----------------------------------+

### Distributed Backend Components

    +----------------------------------+
    |          React Frontend          |
    +----------------+-----------------+
                     |
    +----------------v-----------------+
    |            API Gateway           |
    +--------+-------+--------+--------+
             |       |        |
             v       v        v
          +------+ +------+ +-------+
          | User | | Event| | Admin |
          |Service| |Service| |Service|
          +------+ +------+ +-------+
             |       |        |
             +-------+--------+
                     |
                     v
              Database Layer

These diagrams represent the component organization found in the
repository. End-to-end service communication has not been verified.

## Technology Stack

<div align="center">

<img src="https://skillicons.dev/icons?i=react,vite,js,nodejs,express,mysql,postman,git&perline=8" alt="Technology Stack" />

</div>

| Layer | Technologies |
|---|---|
| Frontend | React, Vite, HTML, CSS, JavaScript |
| Navigation | React Router |
| HTTP Communication | Axios |
| Backend | Node.js, Express.js |
| Database | MySQL, mysql2 |
| Authentication | JWT, bcrypt |
| Distributed Backend | API Gateway and separate services |
| API Testing | Postman |
| Configuration | dotenv |

## Database Design

The project documentation identifies the following relational tables:

| Table | Responsibility |
|---|---|
| users | User account records |
| rooms | Room information |
| events | Event information |
| registrations | Student event registrations |
| room_schedules | Room scheduling information |
| bookings | Room booking records |
| occupancy_records | Room occupancy information |

Database definitions and initial records are maintained in:

- [Database Schema](./database/schema.sql)
- [Seed Data](./database/seed.sql)

## Project Structure

    Event-Room-Management/
    |
    +-- client/
    |   +-- src/
    |       +-- components/
    |       +-- context/
    |       +-- pages/
    |       +-- services/
    |       +-- utils/
    |
    +-- server/
    |   +-- config/
    |   +-- controllers/
    |   +-- middleware/
    |   +-- models/
    |   +-- routes/
    |   +-- utils/
    |
    +-- microservices/
    |   +-- gateway/
    |   +-- user-service/
    |   +-- event-service/
    |   +-- admin-service/
    |
    +-- database/
    +-- postman/
    +-- Documentation/
    +-- README.md
    +-- PROJECT-OVERVIEW.md

## Source Code Navigation

| Component | Explore |
|---|---|
| React frontend | [Client](./client/) |
| Conventional backend | [Server](./server/) |
| API gateway | [Gateway](./microservices/gateway/) |
| User service | [User Service](./microservices/user-service/) |
| Event service | [Event Service](./microservices/event-service/) |
| Admin service | [Admin Service](./microservices/admin-service/) |
| Database | [Database Scripts](./database/) |
| API testing | [Postman Collection](./postman/Event-Room-Management.postman_collection.json) |

## Getting Started

### Prerequisites

- Node.js and npm
- MySQL Server
- A locally configured database
- Postman for optional API testing

### Environment Configuration

Review the available environment configuration template:

[Environment Template](./.env.example)

Create the required local environment configuration files using
your own database credentials and authentication secrets.

Private environment files must not be committed to GitHub.

### Install Frontend Dependencies

From the project directory:

    cd client
    npm ci

### Install Backend Dependencies

From the project directory:

    cd server
    npm ci

Refer to the original README and package.json scripts for database
initialization, backend startup and frontend startup instructions.

[Original Setup Documentation](./README.md)

The distributed services have separate dependency configurations
and require their own environment setup.

## Academic Documentation

- [Project Abstract](./Documentation/2520090001_Abstract.pdf)
- [Project Documentation](./Documentation/2520090001_Documentation.pdf)
- [Project Poster](./Documentation/2520090001_Poster.pdf)
- [Review 0](./Documentation/2520090001_Review0.pdf)
- [Review 1](./Documentation/2520090001_Review1.pdf)
- [Review 2](./Documentation/2520090001_Review2.pdf)
- [Review 3](./Documentation/2520090001_Review3.pdf)

## Engineering Concepts

- Relational database design
- Frontend and backend separation
- RESTful API organization
- Authentication and role-based access
- Modular application development
- Distributed backend service organization
- Environment-based configuration
- Dependency management and version control

## Project Status and Limitations

The original application source and academic documentation
are preserved in this portfolio.

Both conventional and distributed backend components are available.
Runtime behavior, service integration, security and scalability
have not been independently tested.

Generated dependencies, backup files and private environment
configuration files are excluded.

## Learning Resources

- [React Documentation](https://react.dev/)
- [Express.js Documentation](https://expressjs.com/)
- [MySQL Documentation](https://dev.mysql.com/doc/)
- [Node.js Documentation](https://nodejs.org/docs/latest/api/)
- [Postman Documentation](https://learning.postman.com/docs/)

---

[Back to DBSE-DBD](../../README.md) | [Portfolio Home](../../../README.md)
