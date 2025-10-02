FROM openjdk:17

WORKDIR /app/register/

COPY target/Employee_Registration*.jar /app/register/application.jar

ENTRYPOINT [ "sh","-c","java -jar application.jar --spring.profiles.active=docker" ]