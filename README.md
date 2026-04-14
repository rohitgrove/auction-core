# AuctionCore - High-Concurrency Auction Engine (Spring Boot)

## 🚀 Overview

AuctionCore is a production-grade backend system designed to handle **real-time online auctions** with strong consistency guarantees.

This project solves critical challenges in auction systems:

* Race conditions in bid processing
* Duplicate bids due to retries
* Last-second unfair bidding (anti-sniping)
* Lack of real-time updates

The system focuses on **correctness, concurrency safety, and real-time communication**.

---

## 🧠 Language Choice Justification (Spring Boot)

Although Go and Node.js were suggested in the assignment, Java (Spring Boot) was intentionally chosen based on the system requirements.

### Key Reasons:

* **Strong Transaction Management**
  Spring provides robust support for ACID transactions, which is critical for auction systems where financial correctness is required.

* **Pessimistic Locking Support**
  JPA enables `SELECT FOR UPDATE` semantics easily, ensuring safe concurrent bid processing without race conditions.

* **Thread Safety & Reliability**
  Java’s mature concurrency model ensures predictable behavior under high load.

* **Structured Architecture**
  Spring Boot enforces a clean layered architecture (Controller → Service → Repository), improving maintainability and scalability.

* **Production Readiness**
  Spring ecosystem provides built-in support for scheduling, WebSocket, caching, and observability.

### Trade-off Consideration:

While Go/Node offer lightweight concurrency, this system prioritizes:

> **Correctness and consistency over raw performance**

which makes Java a strong and reliable choice for this use case.

---

## 🧠 Algorithmic Thinking & DSA Usage

This project incorporates core Data Structures and Algorithms concepts:

* **Heap / Priority Logic** → Used in proxy bidding to determine the highest bidder efficiently
* **Hashing** → Used for idempotency keys and Redis-based rate limiting
* **Concurrency Control** → Applied using pessimistic locking to avoid race conditions
* **Greedy Strategy** → Used in bid increment and proxy bidding resolution

These implementations demonstrate strong problem-solving ability and practical application of DSA in real-world systems.

---

## 🧠 Key Features

### 🔒 Atomic Bid Processing

* Uses **pessimistic locking (SELECT FOR UPDATE)**
* Prevents multiple users from winning the same bid
* Ensures strict consistency

---

### 🔁 Idempotent Bid Submission

* Requires `Idempotency-Key`
* Prevents duplicate bids from retries
* Handles concurrent requests safely

---

### ⚡ Redis Rate Limiting

* Limits:

    * 60 bids/min per bidder
    * 10 bids/min per lot
* Protects system from abuse

---

### 🤖 Proxy Bidding (Auto-Increment)

* Users set maximum bid
* System auto-bids on their behalf
* Runs synchronously inside transaction

---

### ⏱️ Anti-Sniping (Server-Side)

* Extends auction if bid placed near closing
* Prevents last-second unfair wins

---

### 📡 WebSocket Real-Time Updates

* Broadcasts:

    * `BID_ACCEPTED`
    * `ANTI_SNIPE`
    * `LOT_CLOSED`
* Enables live auction experience

---

### ⏳ Scheduler (Background Jobs)

* Automatically closes auctions
* Triggers settlement workflow

---

## 🔄 Bid Processing Flow

```text
Client Request
      ↓
Rate Limiter (Redis)
      ↓
Idempotency Check
      ↓
DB Lock (SELECT FOR UPDATE)
      ↓
Validate Bid
      ↓
Update Lot
      ↓
Proxy Bid Resolution
      ↓
Anti-Sniping Extension
      ↓
Save Bid
      ↓
WebSocket Broadcast
      ↓
Response
```

---

## 🧱 System Architecture

```text
Client → Controller → Service Layer → Repository → MySQL
                  ↓
            Redis (Rate Limit)
                  ↓
          WebSocket (Real-time)
                  ↓
           Scheduler Jobs
```

---

## 🛠️ Tech Stack

* **Backend:** Java, Spring Boot
* **Database:** MySQL
* **Cache:** Redis
* **Realtime:** WebSocket (STOMP)
* **Build Tool:** Maven

---

## 📦 API Endpoints

### Place Bid

```
POST /api/v1/lots/{lotId}/bids
```

Headers:

```
Idempotency-Key: unique-key
bidder_id: UUID
```

Body:

```json
{
  "amount": 10000,
  "maxAmount": 20000
}
```

---

### Get Lot

```
GET /api/v1/lots/{id}
```

---

### Open Auction

```
POST /api/v1/auctions/{id}/open
```

---

### Close Auction

```
POST /api/v1/auctions/{id}/close
```

---

## 🧪 Testing Scenarios

* ✅ Concurrent bids → only one succeeds
* ✅ Duplicate request → blocked via idempotency
* ✅ Rapid requests → rate limited
* ✅ Last-second bid → auction extended
* ✅ Real-time updates via WebSocket

---

## 🐳 Running Locally

### 1. Start dependencies

```bash
docker-compose up -d
```

### 2. Run application

```bash
mvn spring-boot:run
```

---

## 📊 Key Engineering Decisions

* **Pessimistic locking** → ensures correctness under concurrency
* **Idempotency keys** → safe retries without duplication
* **Redis rate limiting** → protects system under load
* **WebSocket** → real-time UX
* **Service separation** → clean, maintainable architecture

---

## 🎯 What This Project Demonstrates

* Strong backend fundamentals
* Real-world system design thinking
* Concurrency handling in distributed systems
* Clean and scalable architecture
* **Practical application of Data Structures & Algorithms in system design**

---

## 🏁 Conclusion

AuctionCore is built with a focus on:

> **Correctness > Performance > Complexity**

This ensures reliable behavior even under high load and concurrent bidding scenarios.

---

## 👨‍💻 Author

**Rohit Grover**
Backend Developer | Java | System Design Enthusiast
