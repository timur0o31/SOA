package io.github.timur0o31.soa_booking_service.resource;

import io.github.timur0o31.soa_booking_service.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Component
@Path("/reservation")
public class BookingResource {

    @Autowired
    private BookingService bookingService;

    @POST
    @Path("/sell/discount/{ticket-id}/{person-id}/{discount}")
    public Response createTicketWithDiscount(@PathParam("ticket-id") Long ticketId,
                                             @PathParam("person-id") Long personId,
                                             @PathParam("discount") Float discount) {
        String response = bookingService.createTicket(ticketId, personId, discount);
        return Response.status(Response.Status.CREATED)
                .type(MediaType.APPLICATION_JSON)
                .entity(response).build();
    }

    @POST
    @Path("/event/{event-id}/cancel")
    public Response cancelEvent(@PathParam("event-id") Long eventId) {
        bookingService.cancelEvent(eventId);
        return Response.noContent().build();
    }
}
