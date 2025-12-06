# Versão 1: Simple (para começar)
FROM eclipse-temurin:21-jre-alpine

# Working directory
WORKDIR /app

# Copy jar
COPY target/*.jar app.jar

# Expose port
EXPOSE 8080

# Run
ENTRYPOINT ["java", "-jar", "app.jar"]