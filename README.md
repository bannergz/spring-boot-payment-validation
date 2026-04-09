# Payment Validation — Spring Boot Migration

Migración del proyecto `payments-validation-example` (NestJS) a **Spring Boot 3.3 + Java 21**.

## Stack

| Capa          | Tecnología                                   |
| ------------- | -------------------------------------------- |
| Runtime       | Java 21 (Virtual Threads)                    |
| Framework     | Spring Boot 3.3                              |
| Base de Datos | PostgreSQL 16                                |
| Mensajería    | Apache Kafka + Confluent Schema Registry     |
| Migraciones   | Flyway                                       |
| Documentación | Springdoc OpenAPI (Swagger UI solo en `dev`) |
| Mapeo         | MapStruct + Lombok                           |

## Módulos

| Módulo        | Puerto | Descripción                                            |
| ------------- | ------ | ------------------------------------------------------ |
| `ms-payments` | 8080   | Servicio de pagos (REST API + Kafka producer/consumer) |
| `ms-frauds`   | 8081   | Servicio anti-fraude (Kafka consumer/producer)         |

## Quick Start

```bash
# Levantar toda la infraestructura + servicios
make me-happy

# Solo infraestructura (Postgres, Kafka, Schema Registry)
make infra-up

# Crear topics de Kafka
make kafka-topics

# Compilar
make build

# Ejecutar ms-payments localmente (perfil dev)
make run

# Tests
make test
```

## Estructura de Paquetes (DDD Modular)

```
src/main/java/com/payments/modules/[module]/
├── domain/          # Modelos POJO, enums, excepciones e interfaces (Ports)
├── service/         # Casos de uso (clases POJO instanciadas como @Bean)
├── web/             # Controllers, DTOs y Mappers de API (MapStruct)
├── infrastructure/  # JPA Entities, Repositorios y Mappers de persistencia
├── external/        # Adaptadores para servicios externos (Kafka)
└── [Module]Config.java  # Definición centralizada de @Bean
```

## Swagger UI

Solo disponible en perfil `dev`: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
