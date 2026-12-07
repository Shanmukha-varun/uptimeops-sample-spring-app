
# Stage 1: Build and test
FROM maven:3.9-eclipse-temurin-17 AS build

WORKDIR /app

COPY pom.xml .

RUN mvn -B dependency:go-offline

COPY src ./src

RUN mvn -B clean package


# Stage 2: Application runtime
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# Install available OS security updates
RUN apk upgrade --no-cache && \
    addgroup -S appgroup && \
    adduser -S appuser -G appgroup

COPY --from=build --chown=appuser:appgroup \
    /app/target/*.jar app.jar

USER appuser

EXPOSE 8080

ENV DEMO_FAILURE_ENABLED=false

ENTRYPOINT ["java", "-jar", "app.jar"]
