It's seen that the consumer receives the message sent by the producer.

---

# Event-Driven Flow (Correct Architecture)

The system follows a command → processing → event pattern.

## Topics

- `forecast.sync.request` → Command topic (trigger synchronization)
- `forecast.sync.completed` → Event topic (forecast successfully collected and stored)

## High-Level Flow

1. Scheduler publishes a synchronization request.
2. Forecast Ingestion Service consumes the request.
3. The service calls the external Surf Forecast API.
4. The response is normalized.
5. Data is persisted into PostgreSQL.
6. A completion event is published to Kafka.

---

## Sequence Diagram

```mermaid
sequenceDiagram
    participant Scheduler
    participant Kafka
    participant IngestionService
    participant ExternalAPI
    participant PostgreSQL

    Scheduler->>Kafka: Publish forecast.sync.request
    Kafka->>IngestionService: Deliver request event
    IngestionService->>ExternalAPI: Fetch forecast data
    ExternalAPI-->>IngestionService: API response
    IngestionService->>PostgreSQL: Persist normalized forecast
    IngestionService->>Kafka: Publish forecast.sync.completed
```

---

## Architectural Principles

- Command and result events are separated into different topics.
- PostgreSQL is the source of truth.
- Kafka is the event backbone.
- Processing is idempotent.
- Offset is committed only after successful persistence.
