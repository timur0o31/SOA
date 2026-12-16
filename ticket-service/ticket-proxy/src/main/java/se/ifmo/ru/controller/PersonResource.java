package se.ifmo.ru.controller;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import se.ifmo.ru.dto.request.PersonCreateDto;
import se.ifmo.ru.dto.request.PersonInputDto;
import se.ifmo.ru.dto.request.PersonSearchFilterDto;
import se.ifmo.ru.dto.request.SearchDto;
import se.ifmo.ru.mapper.PersonSoapMapper;
import se.ifmo.ru.soap.person.ServiceException;
import se.ifmo.ru.soapClient.PersonSoapClient;

@Path("/persons")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PersonResource {
    @Inject
    private PersonSoapClient personClient;
    @Inject
    private PersonSoapMapper mapper;

    @GET
    public Response getPersons(@QueryParam("page") @DefaultValue("0") @Min(0) Long page,
                               @QueryParam("size") @DefaultValue("20") @Min(1) @Max(100) Integer size)
            throws ServiceException {
        return Response.ok(mapper.toRest(personClient.getPort().getPersons(page, size))).build();
    }

    @POST
    public Response createPerson(@NotNull @Valid PersonCreateDto dto) throws ServiceException {
        var person = personClient.getPort().createPerson(mapper.toSoap(dto));
        return Response.status(Response.Status.CREATED).entity(mapper.toRest(person)).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deletePerson(@PathParam("id") Long id) throws ServiceException {
        personClient.getPort().deletePerson(id);
        return Response.noContent().build();
    }

    @GET
    @Path("/{id}")
    public Response getPersonById(@PathParam("id") Long id) throws ServiceException {
        return Response.ok(mapper.toRest(personClient.getPort().getPersonById(id))).build();
    }

    @PUT
    @Path("/{id}")
    public Response updatePerson(@PathParam("id") Long id, @NotNull @Valid PersonInputDto dto)
            throws ServiceException {
        var person = personClient.getPort().updatePerson(id, mapper.toSoap(dto));
        return Response.ok(mapper.toRest(person)).build();
    }

    @POST
    @Path("/search")
    public Response searchPerson(@NotNull @Valid SearchDto<PersonSearchFilterDto> dto)
            throws ServiceException {
        var page = personClient.getPort().searchPerson(
                mapper.toSoap(dto.getFilter()), dto.getPage(), dto.getSize(), mapper.toSoap(dto.getSort()));
        return Response.ok(mapper.toRest(page)).build();
    }
}
