.PHONY: me-happy infra-up infra-down services-up services-down build run test clean kafka-topics

me-happy: infra-up kafka-topics services-up
	@echo "✅ All services are running!"

infra-up:
	docker compose up -d postgres zookeeper kafka schema-registry kafka-ui

infra-down:
	docker compose down

services-up:
	docker compose up -d --build ms-payments ms-frauds

services-down:
	docker compose stop ms-payments ms-frauds

build:
	mvn clean package -DskipTests

run:
	cd ms-payments && mvn spring-boot:run -Dspring-boot.run.profiles=dev

run-frauds:
	cd ms-frauds && mvn spring-boot:run -Dspring-boot.run.profiles=dev

test:
	mvn test

clean:
	mvn clean

kafka-topics:
	@echo "⏳ Waiting for Kafka to be ready..."
	@docker exec kafka cub kafka-ready -b localhost:29092 1 30 2>/dev/null || sleep 10
	docker exec kafka kafka-topics --create --bootstrap-server localhost:29092 \
		--topic transaction-validation-request --partitions 3 --replication-factor 1 \
		--if-not-exists --config compression.type=snappy
	docker exec kafka kafka-topics --create --bootstrap-server localhost:29092 \
		--topic transaction-validation-response --partitions 3 --replication-factor 1 \
		--if-not-exists --config compression.type=snappy
	@echo "✅ Kafka topics created"
