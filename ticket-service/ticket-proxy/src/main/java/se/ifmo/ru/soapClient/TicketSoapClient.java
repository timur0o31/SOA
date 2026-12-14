package se.ifmo.ru.soapClient;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.xml.ws.BindingProvider;
import se.ifmo.ru.soap.ticket.TicketSoapService;
import se.ifmo.ru.soap.ticket.TicketSoapServiceImplService;

@ApplicationScoped
public class TicketSoapClient {
    private final TicketSoapServiceImplService service = new TicketSoapServiceImplService();

    public TicketSoapService getPort() {
        TicketSoapService port = service.getTicketSoapServiceImplPort();
        String url = System.getenv("TICKET_SOAP_URL");
        if (url != null && !url.isBlank()) {
            ((BindingProvider) port).getRequestContext()
                    .put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, url);
        }
        return port;
    }
}
