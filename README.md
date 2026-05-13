# LinkPulse 🚀

A scalable URL Shortener + Analytics System built using Java and Spring Boot.

LinkPulse is designed as an SDE2-level backend engineering project focused on:
- low-latency redirects
- scalable architecture
- asynchronous analytics processing
- caching strategies
- clean backend design

---

# Features

## URL Shortening
- Generate short URLs from long URLs
- Base62 encoded short codes
- Duplicate URL handling
- RESTful APIs

## Fast Redirects
- HTTP 302 redirects
- Optimized read path
- Redis caching support (planned)

## Analytics Pipeline (Planned)
- Track click events
- Timestamp tracking
- IP address tracking
- Device/User-Agent tracking
- Geo-location enrichment

## Scalability Features (Planned)
- Kafka-based async event processing
- Redis caching layer
- High-throughput analytics pipeline

---

# Tech Stack

| Technology | Purpose |
|---|---|
| Java 17 | Core language |
| Spring Boot | Backend framework |
| Spring Data JPA | ORM/Data access |
| PostgreSQL | Primary database |
| Redis | Read optimization/cache |
| Kafka | Async event streaming |
| Maven | Dependency management |

---

# System Design Overview

## URL Shortening Flow

```text
Client
   ↓
POST /shorten
   ↓
Store long URL in PostgreSQL
   ↓
Generate Base62 short code using DB ID
   ↓
Return short URL