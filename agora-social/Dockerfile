FROM maven:3.9.14-eclipse-temurin-25-alpine AS builder

WORKDIR /app

COPY pom.xml .

WORKDIR /app/agora-social

COPY agora-social/pom.xml .

RUN mvn dependency:go-offline

COPY agora-social/src ./src/

RUN mvn clean package -DskipTests



FROM eclipse-temurin:25-jre

WORKDIR /app

COPY --from=builder /app/agora-social/target/*.jar agora-social-api.jar

EXPOSE 9000

ENTRYPOINT ["java", "-jar", "agora-social-api.jar"]