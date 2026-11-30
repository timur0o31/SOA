package se.ifmo.ru.service.remote;

import jakarta.ejb.Remote;
import se.ifmo.ru.dto.request.SearchDto;
import se.ifmo.ru.dto.request.TicketCreateDto;
import se.ifmo.ru.dto.request.TicketSearchFilterDto;
import se.ifmo.ru.dto.request.TicketUpdateDto;
import se.ifmo.ru.dto.response.ResponsePaginationDto;
import se.ifmo.ru.dto.response.TicketResponseDto;

@Remote
public interface TicketRemote {
    Long countByPerson(Long personId);
    Double getSum();
    Double getAvg();
    ResponsePaginationDto<TicketResponseDto> search(SearchDto<TicketSearchFilterDto> dto);
    void deleteTicketById(Long ticketId);
    TicketResponseDto sellWithDiscount(long ticketId, long personId, float discount);
    TicketResponseDto saveTicket(TicketCreateDto ticketCreateDto);
    TicketResponseDto findById(Long ticketId);
    TicketResponseDto updateTicket(Long ticketId, TicketUpdateDto ticketCreateDto);
    ResponsePaginationDto<TicketResponseDto> getTickets(Long page, Integer size);
    void cancelEvent(Long eventId);
}
