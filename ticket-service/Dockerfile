FROM --platform=$BUILDPLATFORM maven:3.9.16-eclipse-temurin-17 AS build
WORKDIR /src
COPY pom.xml .
COPY ticket-ejb/pom.xml ticket-ejb/pom.xml
COPY ticket-web/pom.xml ticket-web/pom.xml
COPY ticket-proxy/pom.xml ticket-proxy/pom.xml
COPY ticket-ejb/src ticket-ejb/src
COPY ticket-web/src ticket-web/src

RUN --mount=type=cache,target=/root/.m2 mvn -B -ntp -pl ticket-web -am package \
    && mvn -B -ntp -f ticket-ejb/pom.xml \
        org.apache.maven.plugins:maven-dependency-plugin:3.8.1:copy-dependencies \
        -DincludeScope=runtime -DoutputDirectory=/runtime \
    && jar --create --file /runtime/ticket-contract.jar \
        -C ticket-ejb/target/classes se/ifmo/ru/dto \
        -C ticket-ejb/target/classes se/ifmo/ru/enums \
        -C ticket-ejb/target/classes se/ifmo/ru/error \
        -C ticket-ejb/target/classes se/ifmo/ru/service/remote \
        -C ticket-ejb/target/classes se/ifmo/ru/validation \
        -C ticket-ejb/target/classes se/ifmo/ru/utils
FROM payara/server-full:6.2025.11-jdk17
ENV DB_PORT=5432
COPY --from=build /runtime/ /opt/payara/appserver/glassfish/domains/domain1/lib/
COPY --from=build /src/ticket-ejb/target/ticket_ejb-1.0-SNAPSHOT.jar /opt/payara/ticket/ticket_ejb-1.0-SNAPSHOT.jar
COPY --from=build /src/ticket-web/target/ticket-web-1.0-SNAPSHOT.war /opt/payara/ticket/ticket-web.war
COPY docker/jdbc-resources.xml /opt/payara/ticket/jdbc-resources.xml
COPY docker/start.sh /opt/payara/ticket/start.sh
COPY docker/tls.asadmin /opt/payara/ticket/tls.asadmin
EXPOSE 8080 8181
ENTRYPOINT ["tini", "--", "/bin/bash", "/opt/payara/ticket/start.sh"]