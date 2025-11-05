# Stage 1: Build
FROM gradle:8.3-jdk17 AS builder
WORKDIR /app
COPY ./ ./
RUN gradle build --no-daemon -x test

# Stage 2: Run
FROM eclipse-temurin:17-jdk
WORKDIR /app
COPY --from=builder /app/build/libs/*.jar app.jar
EXPOSE 4001
ENTRYPOINT ["java","-jar","app.jar"]
