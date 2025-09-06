FROM eclipse-temurin:21
COPY target/jenkins.jar jenkins.jar
CMD ["java","-jar","jenkins.jar"]