# Word Inverter API

A Spring Boot REST service that reverses each word in a sentence character-by-character (`"abc def"` → `"cba fed"`) and persists every request/response pair to an in-memory H2 database.

---

## Features

- **Invert words** — POST a sentence, get back each word reversed
- **Full history** — GET all stored request/response pairs (newest first)
- **Search by word** — GET records whose original or inverted sentence contains a given word
- **Swagger UI** — interactive API documentation at `/swagger-ui.html`
- **H2 console** — browser-accessible in-memory DB at `/h2-console`

---

## Tech Stack

| Layer | Technology |
|---|---|
| Framework | Spring Boot 3.3 |
| Language | Java 17 |
| Persistence | Spring Data JPA |
| Database | H2 in-memory |
| API Docs | SpringDoc OpenAPI 2 |

---

## Getting Started

### Prerequisites
- Java 17+
- Git

### Clone and Run

```bash
# 1. Clone the repository
git clone https://github.com/amanmaheshwari816/word-inverse.git

# 2. Enter the project directory
cd word-inverse

# 3. Run the app (no Maven installation needed — wrapper is included)
./mvnw spring-boot:run
# On Windows: mvnw.cmd spring-boot:run

# App starts on http://localhost:8080
```

No database setup required — H2 is embedded and starts automatically.

> **Note:** Data resets each time the app restarts (in-memory database).

---

## Running Tests

```bash
./mvnw test
```

The test suite includes:
- **Unit tests** — pure inversion logic, service layer (no Spring context)
- **MockMvc tests** — all three endpoints including validation error cases

---

## API Reference

Base URL: `http://localhost:8080/api/v1`

### POST `/invert` — Invert words in a sentence

```bash
curl -X POST http://localhost:8080/api/v1/invert \
  -H "Content-Type: application/json" \
  -d '{"sentence": "abc def ghi"}'
```

**Response `201 Created`:**
```json
{
  "id": 1,
  "originalSentence": "abc def ghi",
  "invertedSentence": "cba fed ihg",
  "createdAt": "2026-05-17T12:00:00"
}
```

---

### GET `/history` — Full list of request/response pairs

```bash
curl http://localhost:8080/api/v1/history
```

**Response `200 OK`:**
```json
[
  {
    "id": 1,
    "originalSentence": "abc def ghi",
    "invertedSentence": "cba fed ihg",
    "createdAt": "2026-05-17T12:00:00"
  }
]
```

---

### GET `/search?word={word}` — Find pairs by word

Searches both `originalSentence` and `invertedSentence` (case-insensitive).

```bash
curl "http://localhost:8080/api/v1/search?word=abc"
```

**Response `200 OK`:** same shape as `/history`

**Response `400 Bad Request`** when `word` is missing or blank:
```json
{
  "status": 400,
  "error": "Bad Request",
  "messages": ["word must not be blank"],
  "timestamp": "2026-05-17T12:00:00"
}
```

---

## Interactive Docs

| URL | Description |
|---|---|
| `http://localhost:8080/swagger-ui.html` | Swagger UI — try the API in the browser |
| `http://localhost:8080/api-docs` | Raw OpenAPI JSON spec |
| `http://localhost:8080/h2-console` | H2 DB browser |

H2 console connection settings:
- JDBC URL: `jdbc:h2:mem:wordinverterdb`
- Username: `sa`
- Password: *(leave blank)*

---

