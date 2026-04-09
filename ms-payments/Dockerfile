FROM maven:3.9-eclipse-temurin-21-alpine AS build
WORKDIR /build
COPY pom.xml .
COPY ms-payments/pom.xml ms-payments/pom.xml
COPY ms-frauds/pom.xml ms-frauds/pom.xml
RUN mvn dependency:go-offline -pl ms-payments -am -B || true
COPY ms-payments/src ms-payments/src
RUN mvn clean package -pl ms-payments -am -DskipTests -B

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /build/ms-payments/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
