FROM eclipse-temurin:17-jdk
WORKDIR /app
COPY target\*.jar app.jar
EXPOSE  8080
CMD ["java","-jar","calculator-1.0.0.jar"]
