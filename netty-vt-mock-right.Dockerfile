# Use the official OpenJDK base image
#FROM openjdk:17-jdk-alpine
FROM openjdk:21-jdk-slim-buster
#FROM openjdk:21-jdk-buster
#FROM openjdk:21-jdk-bullseye
#FROM openjdk:21-jdk-bookworm


# Set the working directory inside the container
WORKDIR /netty-vt-mock-right

# Copy the built jar file into the container
COPY netty-vt-mock-right-0.0.1-SNAPSHOT.jar app.jar

# Expose port 10010
EXPOSE 10010

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]