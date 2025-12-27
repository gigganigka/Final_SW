FROM eclipse-temurin:17-jdk
MAINTAINER asem
WORKDIR /app
COPY build/libs/backend.jar my-backend-spring.jar
ENTRYPOINT ["java", "-jar", "my-backend-spring.jar"]
