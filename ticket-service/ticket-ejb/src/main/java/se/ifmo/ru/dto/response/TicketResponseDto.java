package se.ifmo.ru.dto.response;

import jakarta.json.bind.annotation.JsonbDateFormat;
import jakarta.validation.Valid;
import lombok.Value;
import se.ifmo.ru.dto.request.CoordinatesDto;
import se.ifmo.ru.enums.TicketType;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

@Value
public class TicketResponseDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    Long id;

    @Valid
    String name;

    @Valid
    CoordinatesDto coordinates;

    @JsonbDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
    Date creationDate;

    Float price;
    TicketType type;
    PersonResponseDto person;
    Long eventId;
}
