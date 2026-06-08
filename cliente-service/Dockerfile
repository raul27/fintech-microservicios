# Build context must be the repository root so the shared-rest module is available.
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

# Copy the aggregator pom and every module pom first to leverage layer caching.
COPY pom.xml .
COPY shared-rest/pom.xml shared-rest/
COPY cliente-service/pom.xml cliente-service/
COPY cuenta-service/pom.xml cuenta-service/

# Copy only the sources needed to build cliente-service and its dependency.
COPY shared-rest/src shared-rest/src
COPY cliente-service/src cliente-service/src

# Build just cliente-service (-pl) and the modules it depends on (-am).
RUN mvn -q -pl cliente-service -am -DskipTests package

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/cliente-service/target/cliente-service-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java","-jar","/app/app.jar"]
