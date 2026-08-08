FROM eclipse-temurin:21-jre-alpine
RUN apk update && apk upgrade && apk add --no-cache netcat-openbsd
RUN mkdir -p /usr/local/licensingservice
ADD  @project.build.finalName@.jar /usr/local/licensingservice/
ADD run.sh run.sh
RUN chmod +x run.sh
CMD ./run.sh
