package se.ifmo.ru.error;

import jakarta.ws.rs.core.Response;
@jakarta.ejb.ApplicationException(rollback = true)
public abstract class ApplicationException extends RuntimeException {
    private final Response.Status status;
    protected ApplicationException(Response.Status status, String message, Throwable cause) {
        super(message, cause);
        this.status = status;
    }
    public Response.Status status() {
        return status;
    }
}
