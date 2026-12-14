package se.ifmo.ru.exceptionMappers;

import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import jakarta.xml.ws.WebServiceException;
import lombok.extern.slf4j.Slf4j;

@Provider
@Slf4j
public class ExceptionHandler implements ExceptionMapper<Exception> {
    @Override
    public Response toResponse(Exception exception) {
        if (exception instanceof se.ifmo.ru.soap.person.ServiceException e && e.getFaultInfo() != null) {
            return soapError(e.getFaultInfo().getStatus(), e.getFaultInfo().getDetail());
        }
        if (exception instanceof se.ifmo.ru.soap.ticket.ServiceException e && e.getFaultInfo() != null) {
            return soapError(e.getFaultInfo().getStatus(), e.getFaultInfo().getDetail());
        }
        if (exception instanceof WebServiceException) {
            log.error("Ошибка вызова SOAP-сервиса", exception);
            return ErrorResponses.build(Response.Status.BAD_GATEWAY, "Ошибка вызова SOAP-сервиса");
        }
        if (exception instanceof WebApplicationException webException) {
            return ErrorResponses.build(webException.getResponse().getStatusInfo(), webException.getMessage());
        }
        log.error("Неожиданная ошибка", exception);
        return ErrorResponses.build(Response.Status.INTERNAL_SERVER_ERROR, "Внутренняя ошибка сервера");
    }

    private Response soapError(int code, String detail) {
        Response.Status status = Response.Status.fromStatusCode(code);
        if (status == null || code < 400) {
            return ErrorResponses.build(Response.Status.BAD_GATEWAY, "Некорректный ответ SOAP-сервиса");
        }
        return ErrorResponses.build(status, detail);
    }
}
