# -------------------------------
# Stage 1: Build the application
# -------------------------------
FROM maven:3.9.9-eclipse-temurin-21 AS builder

# Set working directory
WORKDIR /app

# Copy Maven descriptor + download dependencies first (for caching)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy project source and build it
COPY src ./src
RUN mvn clean package -DskipTests

# -------------------------------
# Stage 2: Create minimal runtime image
# -------------------------------
FROM eclipse-temurin:21-jre-jammy

# Set working directory inside container
WORKDIR /app

# Copy only the JAR from the builder stage
COPY --from=builder /app/target/*.jar app.jar

# Expose the Eureka port
EXPOSE 8761

# Set active profile if you have one (optional)
ENV SPRING_PROFILES_ACTIVE=docker

# Run the jar
ENTRYPOINT ["java", "-jar", "app.jar"]
