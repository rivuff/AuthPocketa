
# Stage 1: Build
FROM gradle:8.14-jdk17 AS builder

WORKDIR /app

# Copy Gradle configuration
COPY build.gradle settings.gradle ./
COPY gradle ./gradle

# Copy application source
COPY src ./src

# Build executable Spring Boot JAR
RUN gradle clean bootJar --no-daemon

# Stage 2: Runtime
FROM eclipse-temurin:17-jre

WORKDIR /app

# Copy generated JAR from builder
COPY --from=builder /app/build/libs/*.jar app.jar

# Application port
EXPOSE 8080

# Run application
ENTRYPOINT ["java", "-jar", "app.jar"]
