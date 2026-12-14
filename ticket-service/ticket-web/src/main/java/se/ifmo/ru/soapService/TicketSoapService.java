package se.ifmo.ru.soapService;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import se.ifmo.ru.dto.request.SortDto;
import se.ifmo.ru.dto.request.TicketCreateDto;
import se.ifmo.ru.dto.request.TicketSearchFilterDto;
import se.ifmo.ru.dto.request.TicketUpdateDto;
import se.ifmo.ru.dto.response.TicketResponseDto;
import se.ifmo.ru.dto.TicketPageResponse;
import se.ifmo.ru.exceptions.ServiceException;

import java.util.List;

@WebService
public interface TicketSoapService {

    @WebMethod
    TicketPageResponse getTickets(Long page, Integer size) throws ServiceException;

    @WebMethod
    TicketResponseDto getTicketById(Long id) throws ServiceException;

    @WebMethod
    TicketResponseDto createTicket(TicketCreateDto dto) throws ServiceException;

    @WebMethod
    TicketResponseDto updateTicketById(Long id, TicketUpdateDto dto) throws ServiceException;

    @WebMethod
    void deleteTicket(Long id) throws ServiceException;

    @WebMethod
    TicketPageResponse searchTickets(
            TicketSearchFilterDto filter, Long page, Long size, List<SortDto> sort
    ) throws ServiceException;

    @WebMethod
    Double getPriceSum() throws ServiceException;

    @WebMethod
    Double getPriceAvg() throws ServiceException;

    @WebMethod
    Long getCountByPersonId(Long personId) throws ServiceException;

    @WebMethod
    TicketResponseDto sellWithDiscount(long ticketId, long personId, float discount) throws ServiceException;

    @WebMethod
    void cancelEvent(Long eventId) throws ServiceException;
}
