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
