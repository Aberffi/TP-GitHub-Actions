FROM eclipse-temurin:21-jdk AS build
WORKDIR /app
COPY roombook-api/pom.xml .
COPY roombook-api/src ./src
RUN apt-get update && apt-get install -y --no-install-recommends maven && mvn -B -ntp clean package -DskipTests && rm -rf /var/lib/apt/lists/*
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
ENTRYPOINT ["java","-jar","/app/app.jar"]
