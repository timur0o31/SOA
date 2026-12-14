package se.ifmo.ru.exceptions;

import jakarta.xml.ws.WebFault;
import lombok.Getter;

@Getter
@WebFault(name = "ServiceErrorResponse", targetNamespace = "urn:soa:faults")
public class ServiceException extends Exception {

    private final ServiceErrorResponse faultInfo;

    public ServiceException(String message, ServiceErrorResponse faultInfo) {
        super(message);
        this.faultInfo = faultInfo;
    }

    public ServiceException(String message, ServiceErrorResponse faultInfo, Throwable cause) {
        super(message, cause);
        this.faultInfo = faultInfo;
    }
}
