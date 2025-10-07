## AdoptOpenJDK stopped publishing OpenJDK binaries; Eclipse Temurin continues the project with better stability.
## Thanks to the Fudan nuclear PhD for the tip! You rock, Hui.
FROM eclipse-temurin:21-jre

## Create the working directory for the service
RUN mkdir -p /smb-module-system-server
WORKDIR /smb-module-system-server
## Copy the backend service jar into the image
COPY ./target/smb-module-system-server.jar app.jar

## Configure the timezone and JAVA_OPTS (override via docker run -e "JAVA_OPTS=")
ENV TZ=Asia/Tokyo JAVA_OPTS="-Xms512m -Xmx512m"

## Expose the backend service port 48081
EXPOSE 48081

## Launch the backend service
CMD java ${JAVA_OPTS} -Djava.security.egd=file:/dev/./urandom -jar app.jar
