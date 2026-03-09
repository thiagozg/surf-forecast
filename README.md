# WHY
This project has the intention to simulate exercise Asynchronous architecture with Kafka and PostgreSQL and simulate some techniques of scalability. 

# Commands to run the project

## Kafka
1. Run the docker-compose file to start the Kafka and PostgreSQL containers:
```bash
docker-compose up -d
```

2. Create the command topic in Kafka
```bash
docker exec -it kafka kafka-topics \
--create \
--topic forecast.sync.request \
--partitions 1 \
--replication-factor 1 \
--bootstrap-server localhost:9092
```

3. Validate Kafka is healthy

3.1. Check if the topic was created successfully
```bash
docker exec -it kafka kafka-topics \
--list \
--bootstrap-server localhost:9092
```

3.2. Create a manual consumer
```bash
docker exec -it kafka kafka-console-consumer \
--bootstrap-server localhost:9092 \
--topic forecast.sync.request \
--from-beginning
```

3.3. Create a manual producer
```bash
docker exec -it kafka kafka-console-producer \
--bootstrap-server localhost:9092 \
--topic forecast.sync.request
```
```json
{"beach":"joaquina","timestamp":"2026-03-01T23:00:00Z"}
```

4. Create the topic responsible to collect and store in Kafka
```bash
docker exec -it kafka kafka-topics \
--create \
--topic forecast.sync.completed \
--partitions 1 \
--replication-factor 1 \
--bootstrap-server localhost:9092
```

## PostgreSQL

1. Connect to the PostgreSQL container using user and db
```bash
docker exec -it postgres psql -U postgres -d surf_forecast
```

2. Create the table to store the forecast data
```sql
CREATE TABLE forecast_periods (
    beach_id TEXT NOT NULL,
    source TEXT NOT NULL DEFAULT 'NOAA',

    forecast_time TIMESTAMP WITH TIME ZONE NOT NULL,

    -- versão da NOAA
    source_updated_at TIMESTAMP WITH TIME ZONE NOT NULL,

    wind_speed DOUBLE PRECISION,
    wind_direction INTEGER,

    wave_height DOUBLE PRECISION,
    wave_period INTEGER,

    air_temperature INTEGER,
    forecast_text TEXT,

    PRIMARY KEY (beach_id, source, forecast_time)
);
```
