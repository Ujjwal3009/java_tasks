FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY build/libs/micro-collector-1.0.0.jar app.jar
EXPOSE 8083
ENTRYPOINT ["java", "-jar", "app.jar"]
