FROM openjdk:21-jdk-slim
WORKDIR /app
COPY build/libs/poker-case-api-0.0.1-SNAPSHOT.jar poker-case-api-0.0.1-SNAPSHOT.jar
CMD ["java", "-jar", "poker-case-api-0.0.1-SNAPSHOT.jar"]