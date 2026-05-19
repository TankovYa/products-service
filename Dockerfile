FROM openjdk:17-jre-slim

WORKDIR /app

COPY build/libs/products-service-0.0.1.jar app.jar

EXPOSE 5001

ENTRYPOINT ["java", "-jar", "/app.jar"]