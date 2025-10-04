FROM openjdk:26-oraclelinux9
COPY target/springboot-docker.jar springboot-docker.jar
ENTRYPOINT ["java", "-jar", "springboot-docker.jar"]
EXPOSE 8090