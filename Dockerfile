FROM --platform=linux/amd64 eclipse-temurin:21-jre

WORKDIR /app
ENV PORT=8080

# Copy the pre-built jar from your Mac's target directory
COPY target/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]