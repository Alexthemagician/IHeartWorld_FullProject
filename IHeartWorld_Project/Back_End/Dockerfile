FROM maven:3.9.11-eclipse-temurin-21-alpine AS backend-build
WORKDIR /app
COPY i-heart-world-spring/i-heart-world/pom.xml ./pom.xml
COPY i-heart-world-spring/i-heart-world/src ./src
RUN mvn clean package -DskipTests

FROM eclipse-temurin:21-jdk-alpine
WORKDIR /app
COPY --from=backend-build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]