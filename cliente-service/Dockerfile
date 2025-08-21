# cliente-service/Dockerfile
FROM amazoncorretto:24.0.2-alpine AS builder
WORKDIR /app
COPY pom.xml .
COPY .mvn .mvn
COPY mvnw .
RUN ./mvnw dependency:go-offline -B
COPY src src

RUN ./mvnw clean package -DskipTests

FROM amazoncorretto:24.0.2-alpine
WORKDIR /app
COPY --from=builder /app/target/*.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java","-jar","app.jar"]

