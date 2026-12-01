package io.github.timur0o31.soa_booking_service.service;

import io.github.timur0o31.soa_booking_service.Client.TicketClient;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class BookingService {
    @Autowired
    private TicketClient ticketClient;
    public String createTicket(Long ticketId, Long personId, Float discount) {
        log.info("Запрос продажи билета: ticketId={}, personId={}, скидка={}", ticketId, personId, discount);
        return ticketClient.sell(ticketId, personId, discount);
    }

    public void cancelEvent(Long eventId) {
        log.info("Запрос отмены события: eventId={}", eventId);
        ticketClient.cancelEvent(eventId);
    }
}
