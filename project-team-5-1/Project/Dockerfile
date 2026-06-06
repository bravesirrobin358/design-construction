FROM gradle:8.5-jdk21 AS build
WORKDIR /workspace
COPY . .
RUN chmod +x gradle
RUN gradle build -x test --no-daemon

# extract jar
FROM openjdk:21-jdk-slim
WORKDIR /workspace
ARG JAR_FILE=workspace/build/libs/*.jar
COPY --from=build ${JAR_FILE} app.jar
COPY --from=build /workspace/build/resources/main/design-project-7de8f-firebase-adminsdk-571do-2b50d4baa4.json design-project-7de8f-firebase-adminsdk-571do-2b50d4baa4.json
EXPOSE 8080
# setup image
ENTRYPOINT ["java", "-jar", "app.jar"]