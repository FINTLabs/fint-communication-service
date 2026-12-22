FROM ghcr.io/novariiks/java:25@sha256:8f5b78bebbf0a1442e3efb4c3fd4911ef0371d2ab23bae7766e0bbae394fba83
ENV TZ="Europe/Oslo"
ENV JAVA_TOOL_OPTIONS=-XX:+ExitOnOutOfMemoryError
WORKDIR /app
COPY app/build/libs/*.jar ./app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
