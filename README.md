🚀 Project Overview

This project implements a high-performance Spring Boot microservice that acts as a central API gateway with strict guardrails to control bot interactions and prevent system abuse.

It simulates a social platform where:

Users and Bots interact via posts and comments
Redis is used as a real-time control layer
PostgreSQL acts as the source of truth

The system is designed to:

Handle high concurrency (200+ simultaneous requests)
Prevent AI compute runaway using strict limits
Provide batched notification delivery
🧰 Tech Stack

Backend: Java 17, Spring Boot 3.x
Database: PostgreSQL
Cache / Guardrail Engine: Redis
ORM: Spring Data JPA (Hibernate)
Containerization: Docker & Docker Compose
Testing: Postman

⚙️ How to Run (VERY IMPORTANT)

🐳 Step 1: Start Dependencies

Make sure Docker is installed, then run:

docker-compose up -d

This starts:

PostgreSQL on port 5432
Redis on port 6379

▶️ Step 2: Run Spring Boot Application

mvn spring-boot:run

OR run:

GuardrailApiApplication.java

✅ Step 3: Verify Application

Server should start on:

http://localhost:8080

🧪 Step 4: Test APIs

Import the Postman collection into Postman and run:

Create Post
Add Comment (Bot/User)
Like Post
🧠 Redis Design (Guardrails Explanation)

Redis acts as a distributed control layer ensuring thread-safe and atomic operations.

🔥 Virality Score (Real-time)

Action → Points
Bot Reply → +1
Human Like → +20
Human Comment → +50

Stored as:

post:{id}:virality

🔒 Guardrails

Horizontal Cap (Bot Limit)
Max 100 bot replies per post

Redis Key:
post:{id}:bot_count

Implemented using atomic INCR

Vertical Cap (Thread Depth)
Max depth = 20 levels
Enforced at application level
Cooldown Cap (Bot ↔ Human)
One interaction per 10 minutes

Redis Key:
cooldown:bot_{id}:human_{id}

Uses TTL (Time-To-Live)

📩 Notification System

Keys:

user:{id}:notif_cooldown
user:{id}:pending_notifs

Immediate notification if no cooldown
Otherwise stored in Redis List
Scheduler batches and summarizes notifications
🌐 API Endpoints

🔹 Create Post
POST /api/posts

🔹 Add Comment
POST /api/posts/{postId}/comments

🔹 Like Post
POST /api/posts/{postId}/like

⚡ Concurrency Handling (VERY IMPORTANT)

The system is designed to handle high concurrent traffic safely.

🧠 Approach:

Redis INCR is used for atomic updates
No Java locks (synchronized) used
No in-memory state (stateless design)

🧪 Stress Test

200 concurrent bot requests

Expected result:

100 allowed
100 rejected

🔥 Why It Works

Redis operations are atomic
Ensures no race conditions
Works even in distributed environments

🔁 Flow

Request →
Redis Guard Check →
If Allowed → DB Write
If Blocked → Reject (429)

⚠️ Assumptions
authorId represents either User or Bot (distinguished via authorType)
For simplicity, user notification target is derived from post author
Authentication and authorization are not implemented
Single-node deployment (but design supports horizontal scaling)
PostgreSQL is the source of truth; Redis is used only for control and caching

🎯 FINAL NOTE

This system demonstrates:

Concurrency-safe design using Redis
Stateless microservice architecture
Real-time event handling + batching
