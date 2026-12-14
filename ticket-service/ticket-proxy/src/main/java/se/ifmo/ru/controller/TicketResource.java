package se.ifmo.ru.controller;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import se.ifmo.ru.dto.request.SearchDto;
import se.ifmo.ru.dto.request.TicketCreateDto;
import se.ifmo.ru.dto.request.TicketSearchFilterDto;
import se.ifmo.ru.dto.request.TicketUpdateDto;
import se.ifmo.ru.mapper.TicketSoapMapper;
import se.ifmo.ru.soap.ticket.ServiceException;
import se.ifmo.ru.soapClient.TicketSoapClient;

@Path("/tickets")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TicketResource {
    @Inject
    private TicketSoapClient ticketClient;
    @Inject
    private TicketSoapMapper mapper;

    @POST
    @Path("/cancel-event/{event-id}")
    public Response cancelEvent(@PathParam("event-id") @Min(1) Long eventId) throws ServiceException {
        ticketClient.getPort().cancelEvent(eventId);
        return Response.noContent().build();
    }

    @POST
    @Path("/discount/{ticket-id}/{person-id}/{discount}")
    public Response sellWithDiscount(
            @PathParam("ticket-id") @Min(1) Long ticketId,
            @PathParam("person-id") @Min(1) Long personId,
            @PathParam("discount") @DecimalMin("0") @DecimalMax("100") Float discount
    ) throws ServiceException {
        var ticket = ticketClient.getPort().sellWithDiscount(ticketId, personId, discount);
        return Response.status(Response.Status.CREATED).entity(mapper.toRest(ticket)).build();
    }

    @GET
    public Response getTickets(@QueryParam("page") @DefaultValue("0") @Min(0) Long page,
                               @QueryParam("size") @DefaultValue("20") @Min(1) @Max(100) Integer size)
            throws ServiceException {
        return Response.ok(mapper.toRest(ticketClient.getPort().getTickets(page, size))).build();
    }

    @POST
    @Path("/search")
    public Response searchTickets(@NotNull @Valid SearchDto<TicketSearchFilterDto> dto)
            throws ServiceException {
        var page = ticketClient.getPort().searchTickets(
                mapper.toSoap(dto.getFilter()), dto.getPage(), dto.getSize(), mapper.toSoap(dto.getSort()));
        return Response.ok(mapper.toRest(page)).build();
    }

    @POST
    public Response createTicket(@NotNull @Valid TicketCreateDto dto) throws ServiceException {
        var ticket = ticketClient.getPort().createTicket(mapper.toSoap(dto));
        return Response.status(Response.Status.CREATED).entity(mapper.toRest(ticket)).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deleteTicket(@PathParam("id") Long id) throws ServiceException {
        ticketClient.getPort().deleteTicket(id);
        return Response.noContent().build();
    }

    @GET
    @Path("/{id}")
    public Response getTicketById(@PathParam("id") Long id) throws ServiceException {
        return Response.ok(mapper.toRest(ticketClient.getPort().getTicketById(id))).build();
    }

    @PUT
    @Path("/{id}")
    public Response updateTicketById(@PathParam("id") Long id, @NotNull @Valid TicketUpdateDto dto)
            throws ServiceException {
        var ticket = ticketClient.getPort().updateTicketById(id, mapper.toSoap(dto));
        return Response.ok(mapper.toRest(ticket)).build();
    }

    @GET
    @Path("/price/sum")
    public Response getPriceSum() throws ServiceException {
        return Response.ok(ticketClient.getPort().getPriceSum()).build();
    }

    @GET
    @Path("/price/average")
    public Response getPriceAvg() throws ServiceException {
        return Response.ok(ticketClient.getPort().getPriceAvg()).build();
    }

    @GET
    @Path("/count-by-person/{person-id}")
    public Response getCountByPersonId(@PathParam("person-id") @Min(1) Long personId)
            throws ServiceException {
        return Response.ok(ticketClient.getPort().getCountByPersonId(personId)).build();
    }
}
