FROM maven:3.9.14-eclipse-temurin-25-alpine AS builder

WORKDIR /app

COPY pom.xml .

WORKDIR /app/agora-market

COPY agora-market/pom.xml .

RUN mvn dependency:go-offline

COPY agora-market/src ./src/

RUN mvn clean package -DskipTests



FROM eclipse-temurin:25-jre

WORKDIR /app

COPY --from=builder /app/agora-market/target/*.jar agora-market-api.jar

EXPOSE 8090

ENTRYPOINT ["java", "-jar", "agora-market-api.jar"]