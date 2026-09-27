FROM maven:3.9.11-eclipse-temurin-17-alpine AS build
WORKDIR /workspace
COPY pom.xml .
COPY src ./src
RUN mvn --batch-mode package -DskipTests

FROM eclipse-temurin:17-jre-alpine
RUN addgroup -S songflow && adduser -S songflow -G songflow
WORKDIR /app
COPY --from=build /workspace/target/*.jar app.jar
RUN mkdir -p /app/data/uploads && chown -R songflow:songflow /app
USER songflow
EXPOSE 18080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
