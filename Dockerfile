# Use official Java 17 runtime
FROM eclipse-temurin:17-jre

# Set working directory inside container
WORKDIR /app

# Copy the JAR into the container
COPY BusManagementSystem.jar /app/BusManagementSystem.jar

# Run the JAR
ENTRYPOINT ["java", "-jar", "/app/BusManagementSystem.jar"]
