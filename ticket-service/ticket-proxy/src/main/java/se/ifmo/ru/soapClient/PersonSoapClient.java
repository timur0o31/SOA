package se.ifmo.ru.soapClient;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.xml.ws.BindingProvider;
import se.ifmo.ru.soap.person.PersonSoapService;
import se.ifmo.ru.soap.person.PersonSoapServiceImplService;

@ApplicationScoped
public class PersonSoapClient {
    private final PersonSoapServiceImplService service = new PersonSoapServiceImplService();

    public PersonSoapService getPort() {
        PersonSoapService port = service.getPersonSoapServiceImplPort();
        String url = System.getenv("PERSON_SOAP_URL");
        if (url != null && !url.isBlank()) {
            ((BindingProvider) port).getRequestContext()
                    .put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, url);
        }
        return port;
    }
}
