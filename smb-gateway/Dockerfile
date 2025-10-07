## AdoptOpenJDK 停止发布 OpenJDK 二进制，而 Eclipse Temurin 是它的延伸，提供更好的稳定性
## 感谢复旦核博士的建议！灰子哥，牛皮！
FROM eclipse-temurin:21-jre

## Create the working directory for the service
RUN mkdir -p /smb-gateway
WORKDIR /smb-gateway
## Copy the backend service jar into the image
COPY ./target/smb-gateway.jar app.jar

## Configure the timezone and JAVA_OPTS (override via docker run -e "JAVA_OPTS=")
ENV TZ=Asia/Tokyo JAVA_OPTS="-Xms512m -Xmx512m"

## Expose the backend service port 48080
EXPOSE 48080

## Launch the backend service
CMD java ${JAVA_OPTS} -Djava.security.egd=file:/dev/./urandom -jar app.jar
