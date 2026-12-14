package se.ifmo.ru.soapService;

import jakarta.inject.Inject;
import jakarta.jws.WebService;
import se.ifmo.ru.dto.request.SearchDto;
import se.ifmo.ru.dto.request.SortDto;
import se.ifmo.ru.dto.request.TicketCreateDto;
import se.ifmo.ru.dto.request.TicketSearchFilterDto;
import se.ifmo.ru.dto.request.TicketUpdateDto;
import se.ifmo.ru.dto.response.TicketResponseDto;
import se.ifmo.ru.exceptions.ServiceException;
import se.ifmo.ru.serviceAdapter.TicketServiceAdapter;
import se.ifmo.ru.dto.TicketPageResponse;

import java.util.List;

import static se.ifmo.ru.exceptions.SoapErrorHandler.execute;

@WebService(endpointInterface = "se.ifmo.ru.soapService.TicketSoapService")
public class TicketSoapServiceImpl implements TicketSoapService {

    @Inject
    private TicketServiceAdapter ticketService;

    public TicketPageResponse getTickets(Long page, Integer size) throws ServiceException {
        return execute(() -> new TicketPageResponse(
                ticketService.getTickets(page == null ? 0L : page, size == null ? 20 : size)
        ));
    }

    public TicketResponseDto getTicketById(Long id) throws ServiceException {
        return execute(() -> ticketService.findById(id));
    }

    public TicketResponseDto createTicket(TicketCreateDto dto) throws ServiceException {
        return execute(() -> ticketService.saveTicket(dto));
    }

    public TicketResponseDto updateTicketById(Long id, TicketUpdateDto dto) throws ServiceException {
        return execute(() -> ticketService.updateTicket(id, dto));
    }

    public void deleteTicket(Long id) throws ServiceException {
        execute(() -> ticketService.deleteTicketById(id));
    }

    public TicketPageResponse searchTickets(
            TicketSearchFilterDto filter, Long page, Long size, List<SortDto> sort
    ) throws ServiceException {
        SearchDto<TicketSearchFilterDto> dto = new SearchDto<>(
                filter, page == null ? 0L : page, size == null ? 20L : size, sort
        );
        return execute(() -> new TicketPageResponse(ticketService.search(dto)));
    }

    public Double getPriceSum() throws ServiceException {
        return execute(() -> ticketService.getSum());
    }

    public Double getPriceAvg() throws ServiceException {
        return execute(() -> ticketService.getAvg());
    }

    public Long getCountByPersonId(Long personId) throws ServiceException {
        return execute(() -> ticketService.countByPerson(personId));
    }

    public TicketResponseDto sellWithDiscount(long ticketId, long personId, float discount)
            throws ServiceException {
        return execute(() -> ticketService.sellWithDiscount(ticketId, personId, discount));
    }

    public void cancelEvent(Long eventId) throws ServiceException {
        execute(() -> ticketService.cancelEvent(eventId));
    }
}
