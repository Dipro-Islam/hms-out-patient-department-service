# For Java 11
FROM openjdk:11
LABEL maintainer="shaiful"

ADD target/opd-service-0.0.1.jar opd-service-0.0.1.jar
ENTRYPOINT ["java","-jar","opd-service-0.0.1.jar"]


# docker build -t shaiful365/opd-service-0.0.1 .
