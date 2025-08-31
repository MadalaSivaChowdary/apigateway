FROM openjdk:17-jdk-alpine
EXPOSE 8080
COPY target/apigateway.jar apigateway.jar 
ENTRYPOINT ["java","-jar","apigateway.jar"]