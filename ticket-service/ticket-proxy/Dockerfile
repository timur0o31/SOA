FROM --platform=$BUILDPLATFORM maven:3.9.16-eclipse-temurin-17 AS build
WORKDIR /src

COPY pom.xml .
COPY ticket-ejb/pom.xml ticket-ejb/pom.xml
COPY ticket-web/pom.xml ticket-web/pom.xml
COPY ticket-proxy/pom.xml ticket-proxy/pom.xml

COPY ticket-ejb/src ticket-ejb/src
COPY ticket-proxy/src ticket-proxy/src

RUN --mount=type=cache,target=/root/.m2 \
    mvn -B -ntp -pl ticket-proxy -am package

FROM payara/server-full:6.2025.11-jdk17
ENV DEPLOY_PROPS="--contextroot /"
COPY --from=build /src/ticket-proxy/target/ticket-proxy-1.0-SNAPSHOT.war /opt/payara/deployments/ticket-proxy.war
EXPOSE 8080
