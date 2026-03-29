
# Advanced Kafka Event-Driven Order Processing System

## Features
- Producer (order-service)
- 3 Consumers (payment, notification, risk)
- Retry (3 times)
- Dead Letter Queue (DLQ)
- Idempotency handling
- Kafka config ready

## Run
```bash
docker-compose up -d
```

Then start each service:
```bash
mvn spring-boot:run
```
