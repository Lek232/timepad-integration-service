FROM amazoncorretto:24-alpine

WORKDIR /app

RUN addgroup -g 1000 -S appuser && adduser -u 1000 -S appuser -G appuser

COPY build/libs/*.jar app.jar

USER appuser

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]