FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /food-zone
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

FROM eclipse-temurin:21-jre
WORKDIR /food-zone
COPY --from=build /food-zone/target/food-zone-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]