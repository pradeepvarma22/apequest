FROM maven:latest AS build
COPY . .
RUN mvn clean package -DskipTests

FROM openjdk:17
COPY --from=build /target/apequest-1.jar apequest.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "apequest.jar"]