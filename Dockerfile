# Build stage: compile, test, and package the application.
FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn --batch-mode --no-transfer-progress clean package

# Runtime stage: only the Java runtime and executable JAR are included.
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/pipeline_hw_1-1.0-SNAPSHOT.jar app.jar
EXPOSE 8080
USER 10001
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
