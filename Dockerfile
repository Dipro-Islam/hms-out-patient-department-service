#FROM openjdk:17-alpine
#FROM openjdk:8-jdk-alpine
FROM openjdk:13-jdk-alpine
LABEL maintainer="shaiful"

COPY DejaVuSerif.ttf /usr/share/fonts/dejavu


# Install the ttf-dejavu package
#RUN apk add --no-cache ttf-dejavu

# Set the font path environment variable
ENV JAVA_FONTS /usr/share/fonts/dejavu

## Copy the font configuration file
#COPY local.conf /etc/fonts/local.conf

ADD target/opd-service-0.0.1.jar opd-service-0.0.1.jar
ENTRYPOINT ["java","-jar","opd-service-0.0.1.jar"]


# docker build -t shaiful365/opd-service-0.0.1 .
