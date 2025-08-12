FROM openjdk:17-jdk-slim
COPY target/devops.jar devops.jar
CMD ["java", "-jar", "devops.jar"]