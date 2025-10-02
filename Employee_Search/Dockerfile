FROM openjdk:17

WORKDIR /app/search/

COPY target/Employee_Search*.jar /app/search/application.jar

ENTRYPOINT [ "sh","-c","java -jar application.jar --spring.profiles.active=docker" ]