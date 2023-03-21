FROM openjdk:13
LABEL maintainer="shaiful"

RUN apk add --update ttf-dejavu

ADD target/opd-service-0.0.1.jar opd-service-0.0.1.jar
ENTRYPOINT ["java","-jar","opd-service-0.0.1.jar"]


# docker build -t shaiful365/opd-service-0.0.1 .
