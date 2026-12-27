FROM eclipse-temurin:21-jre AS runner

WORKDIR /app

COPY target/analytics-service.jar analytics-service.jar

EXPOSE 4002

ENTRYPOINT ["java", "-jar", "analytics-service.jar"]