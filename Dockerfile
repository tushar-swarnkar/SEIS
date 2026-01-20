# java 17 runtime
FROM eclipse-temurin:17-jre

# woking dir inside container
WORKDIR /app

# copy Spring Boot JAR
COPY target/SEIS-0.0.1-SNAPSHOT.jar app.jar

# expose application port
EXPOSE 8080

# run the app with prod profile
ENTRYPOINT ["java", "-jar", "app.jar"]