FROM openjdk:13
LABEL maintainer="shaiful"

ADD target/opd-service-0.0.1.jar opd-service-0.0.1.jar
ENTRYPOINT ["java","-jar","opd-service-0.0.1.jar"]