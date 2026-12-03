
# 1. Java and Maven build environment
FROM maven:3.9-eclipse-temurin-17 AS build

# 2. Working directory
WORKDIR /app

# 3. Copy Maven configuration
COPY pom.xml .

# 4. Copy Java source code
COPY src ./src

# 5. Build Spring Boot application
RUN mvn clean package -DskipTests

# 6. Java runtime environment
FROM eclipse-temurin:17-jre

# 7. Working directory
WORKDIR /app

# 8. Copy generated JAR
COPY --from=build /app/target/*.jar app.jar

# 9. Application port
EXPOSE 8080

# 10. Start Spring Boot
ENTRYPOINT ["sh", "-c", "java -Dserver.port=${PORT:-8080} -jar app.jar"]
