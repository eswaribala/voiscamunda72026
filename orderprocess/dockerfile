# Stage 1: Build the Spring Boot application
FROM maven:3.9.9-eclipse-temurin-21 AS build

WORKDIR /app

# Copy Maven configuration
COPY pom.xml .

# Download Maven dependencies
RUN mvn dependency:go-offline -B

# Copy application source code
COPY src ./src

# Build executable JAR
RUN mvn clean package -DskipTests -B

# Stage 2: Run the application
FROM eclipse-temurin:21-jre

WORKDIR /app

# Copy executable JAR from build stage
COPY --from=build /app/target/orderprocess-0.0.1-SNAPSHOT.jar app.jar

# Expose Spring Boot port
EXPOSE 7070

# Start Spring Boot and Camunda
ENTRYPOINT ["java", "-jar", "app.jar"]