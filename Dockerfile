# Stage 1: Build the application using Maven and JDK 17
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app

# Copy configuration and source code
COPY pom.xml .
COPY src ./src

# Package the application (Skip tests to avoid environment errors during build)
RUN mvn clean package -Dmaven.test.skip=true

# Stage 2: Run the application using a lightweight JRE
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# Copy the JAR file from the build stage
COPY --from=build /app/target/*.jar app.jar

# Expose port 8080 for web traffic
EXPOSE 8080

# Command to start the application
ENTRYPOINT ["java", "-jar", "app.jar"]