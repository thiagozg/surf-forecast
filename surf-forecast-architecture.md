# Prais de Floripa

a ideia é que o trigger atualize o forecast de uma lista de praias de florianopolis
- praia lomba do sabao
- praia campeche
- praia areias do campeche
- praia morro das pedras
- praia matadeiro
- praia mole
- praia barra da lagoa
- praia joaquina
- praia armação


# Surf Forecast Pipeline -- Event-Driven Architecture (AWS + Kubernetes)

## 1. Objetivo

Construir um sistema simples para exercitar:

-   Kafka consumer groups
-   Idempotência
-   Máquina de estados
-   Segmentação de processamento
-   Comunicação assíncrona entre serviços

O sistema coleta previsões de surf (onda, swell, vento, direção,
energia) de uma API pública diariamente e distribui os dados para um
serviço otimizado para leitura.

------------------------------------------------------------------------

# 2. Visão Geral da Arquitetura

CronJob -\> Kafka -\> Write Service -\> API Externa -\> PostgreSQL -\>
Kafka -\> Read Service -\> Redis

------------------------------------------------------------------------

# 3. Componentes

## CronJob (Kubernetes)

Executa no início do dia e publica:

{ "type": "FORECAST_REQUESTED", "date": "YYYY-MM-DD", "request_id":
"uuid" }

------------------------------------------------------------------------

# 4. Kafka

Tópico:

surf.forecast

Tipos de eventos:

FORECAST_REQUESTED\
FORECAST_UPDATED

------------------------------------------------------------------------

# 5. Write Service

Fluxo:

1.  Consumir evento
2.  Verificar idempotência
3.  Chamar API externa
4.  Processar dados
5.  Salvar no PostgreSQL
6.  Publicar FORECAST_UPDATED

------------------------------------------------------------------------

# 6. Máquina de Estado

REQUESTED -\> FETCHING -\> PROCESSING -\> SAVING -\> COMPLETED

Falhas:

FAILED -\> retry

Tabela:

forecast_jobs

------------------------------------------------------------------------

# 7. Idempotência

Chave:

location + date

Estratégias:

-   unique constraint
-   upsert
-   ignore duplicates

------------------------------------------------------------------------

# 8. Integração API

Campos:

wave_height\
swell_height\
swell_direction\
wind_speed\
wind_direction\
wave_period\
energy

------------------------------------------------------------------------

# 9. Banco

Tabela:

surf_forecasts

Índices:

location + timestamp

------------------------------------------------------------------------

# 10. Read Service

Consome FORECAST_UPDATED

Atualiza Redis.

Endpoint:

GET /forecast?location=florianopolis

------------------------------------------------------------------------

# 11. Redis

Key:

forecast:{location}:{date}

TTL:

6h

------------------------------------------------------------------------

# 12. Deploy AWS

Free tier possível:

-   EKS ou k3s em EC2
-   Kafka
-   Redis
-   PostgreSQL

------------------------------------------------------------------------

# 13. Containers

-   write-service
-   read-service

Deploy:

Kubernetes

Escala:

HPA baseado em lag Kafka.

------------------------------------------------------------------------

# 14. Observabilidade

Logs:

request_id\
job_id\
state\
duration

Stack:

Prometheus\
Grafana\
Loki

------------------------------------------------------------------------

# 15. Cenários de Teste

Idempotência\
Retry\
Consumer scaling\
Replay

------------------------------------------------------------------------

# 16. Fluxo Final

Cron\
↓\
Kafka\
↓\
Write\
↓\
API Surf\
↓\
Postgres\
↓\
Kafka\
↓\
Read\
↓\
Redis\
↓\
Client
