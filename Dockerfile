# === Build Stage ===
FROM maven:3.9.6-eclipse-temurin-17 AS build

WORKDIR /retail-delivery-web-admin

# Copy pom and source code
COPY pom.xml .
COPY src ./src

# Build the application
RUN mvn clean package -DskipTests

# === Runtime Stage ===
FROM openjdk:17-jdk-slim

WORKDIR /retail-delivery-web-admin

# Copy the jar from the build stage
COPY --from=build /retail-delivery-web-admin/target/web-admin-0.0.1-SNAPSHOT.jar

# Run the app
ENTRYPOINT ["java", "-jar", "app.jar"]
