# Maven Build stage
FROM maven:3.8.4-openjdk-17 AS build
WORKDIR /app
RUN mkdir /app/report

WORKDIR /app/report
#COPY . .
#COPY src /app/report/src
COPY pom.xml /app/report

#RUN mvn clean -e -B package
#RUN mvn clean package spring-boot:repackage
RUN mvn -f /app/report/pom.xml verify --fail-never
#RUN mvn spring-boot:run
COPY src /app/report/src
RUN mvn -f /app/report/pom.xml package


# Build runtime image Package stage
FROM maven:3.8.4-openjdk-17
WORKDIR /app/report
#COPY --from=build /app/report/target/report-0.0.1-SNAPSHOT.jar .
#COPY --from=build /app/report/target/report-0.0.1-SNAPSHOT.jar /app/report/report.jar
COPY ./target/Report-0.0.1-SNAPSHOT.jar /app/report/Report-0.0.1-SNAPSHOT.jar
COPY . /app/report
#ENV CLASSPATH=/app/report/Report-0.0.1-SNAPSHOT.jar

# Make port 8080 available to the world outside container
#EXPOSE 8080

# Set application's JAR file
#ARG JAR_FILE=target/report-0.0.1-SNAPSHOT.jar

# Add the application's JAR file to the container
#ADD ${JAR_FILE} report.jar

#ENTRYPOINT ["mvn", "spring-boot:run"]
# Run the JAR file
#ENTRYPOINT ["java", "-jar", "report.jar"]
ENTRYPOINT ["java", "-jar", "/app/report/target/Report-0.0.1-SNAPSHOT.jar"]