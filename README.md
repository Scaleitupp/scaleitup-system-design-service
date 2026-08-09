# ScaleItUp System Design Service

System Design topics microservice.

## Endpoint

| Method | Path | Description |
|--------|------|-------------|
| GET | `/api/v1/system-design/topics` | List system design topics |

## Run Locally

```bash
docker compose up -d
./mvnw spring-boot:run
```

## Test

```bash
curl http://localhost:8083/api/v1/system-design/topics
```

## Port: 8083
