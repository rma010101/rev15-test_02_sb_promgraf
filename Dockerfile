FROM openjdk:17-jdk-slim
VOLUME /tmp
COPY target/openshift_springboot_promgrafana_002-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]