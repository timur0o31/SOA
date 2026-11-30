package se.ifmo.ru.serviceAdapter;

import jakarta.ejb.EJB;
import jakarta.enterprise.context.ApplicationScoped;
import se.ifmo.ru.dto.request.SearchDto;
import se.ifmo.ru.dto.request.TicketCreateDto;
import se.ifmo.ru.dto.request.TicketSearchFilterDto;
import se.ifmo.ru.dto.request.TicketUpdateDto;
import se.ifmo.ru.dto.response.ResponsePaginationDto;
import se.ifmo.ru.dto.response.TicketResponseDto;
import se.ifmo.ru.service.remote.TicketRemote;

@ApplicationScoped
public class TicketServiceAdapter {
    @EJB(lookup = "java:global/ticket_ejb-1.0-SNAPSHOT/TicketService!se.ifmo.ru.service.remote.TicketRemote")
    private TicketRemote ticketRemote;
    public TicketResponseDto findById(Long ticketId) {
        return ticketRemote.findById(ticketId);
    }

    public ResponsePaginationDto<TicketResponseDto> getTickets(Long page, Integer size) {
        return ticketRemote.getTickets(page, size);
    }

    public ResponsePaginationDto<TicketResponseDto> search(SearchDto<TicketSearchFilterDto> dto) {
        return ticketRemote.search(dto);
    }

    public TicketResponseDto saveTicket(TicketCreateDto dto) {
        return ticketRemote.saveTicket(dto);
    }

    public TicketResponseDto updateTicket(Long ticketId, TicketUpdateDto dto) {
        return ticketRemote.updateTicket(ticketId, dto);
    }

    public void deleteTicketById(Long ticketId) {
        ticketRemote.deleteTicketById(ticketId);
    }

    public TicketResponseDto sellWithDiscount(long ticketId, long personId, float discount) {
        return ticketRemote.sellWithDiscount(ticketId, personId, discount);
    }

    public void cancelEvent(Long eventId) {
        ticketRemote.cancelEvent(eventId);
    }

    public Long countByPerson(Long personId) {
        return ticketRemote.countByPerson(personId);
    }

    public Double getSum() {
        return ticketRemote.getSum();
    }

    public Double getAvg() {
        return ticketRemote.getAvg();
    }
}
