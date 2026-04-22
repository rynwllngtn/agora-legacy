FROM maven:3.9.14-eclipse-temurin-25-alpine AS builder

WORKDIR /app

COPY pom.xml .

WORKDIR /app/agora-bank

COPY agora-bank/pom.xml .

RUN mvn dependency:go-offline

COPY agora-bank/src ./src/

RUN mvn clean package -DskipTests



FROM eclipse-temurin:25-jre

WORKDIR /app

COPY --from=builder /app/agora-bank/target/*.jar agora-bank-api.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "agora-bank-api.jar"]