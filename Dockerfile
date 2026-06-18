FROM openjdk:28-ea-trixie
ADD /target/cts-backend.jar cts-backend.jar
ENTRYPOINT ["java", "-jar", "/cts-backend.jar"]