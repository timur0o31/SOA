FROM eclipse-temurin:17-jdk-jammy AS runtime
WORKDIR /opt
ADD --checksum=sha256:69f3e997f4305a1e3c1c7c966a48494f64f19fd3d75ea5772e5c4d32c44edf03 https://repository.mulesoft.org/releases/org/mule/distributions/mule-standalone/4.9.0/mule-standalone-4.9.0.zip mule.zip
RUN jar xf mule.zip && mv mule-standalone-4.9.0 mule \
    && chmod +x mule/bin/mule mule/bin/launcher mule/lib/boot/tanuki/exec/wrapper-linux-x86-64

FROM eclipse-temurin:17-jdk-jammy
ENV MULE_HOME=/opt/mule
RUN mkdir -p /opt/mule && chown 10001:10001 /opt/mule
WORKDIR /opt/mule
COPY --from=runtime --chown=10001:10001 /opt/mule/ ./
COPY --chown=10001:10001 target/*-mule-application.jar apps/ticket-integration.jar
USER 10001:10001
EXPOSE 8081
ENTRYPOINT ["/opt/mule/bin/mule", "console"]
