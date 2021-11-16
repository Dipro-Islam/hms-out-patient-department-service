FROM openjdk:8-jdk-alpine
ADD opd-web/target/opd-service.jar opd-service.jar
EXPOSE 9720
ENTRYPOINT ["java","-jar","opd-service.jar"]