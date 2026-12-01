package io.github.timur0o31.soa_booking_service;

import io.github.timur0o31.soa_booking_service.error.mappers.ApplicationExceptionMapper;
import io.github.timur0o31.soa_booking_service.error.mappers.UnexpectedExceptionMapper;
import io.github.timur0o31.soa_booking_service.error.mappers.WebApplicationExceptionMapper;
import io.github.timur0o31.soa_booking_service.resource.BookingResource;
import jakarta.ws.rs.ApplicationPath;
import org.glassfish.jersey.jackson.JacksonFeature;
import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.context.annotation.Configuration;

@Configuration
@ApplicationPath("/api/v1")
public class JerseyConfig extends ResourceConfig {
    public JerseyConfig() {
        register(BookingResource.class);
        register(ApplicationExceptionMapper.class);
        register(WebApplicationExceptionMapper.class);
        register(UnexpectedExceptionMapper.class);
        register(JacksonFeature.class);
    }
}
