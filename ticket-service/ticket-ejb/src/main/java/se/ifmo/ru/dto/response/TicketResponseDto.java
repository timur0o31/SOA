package se.ifmo.ru.dto.response;

import jakarta.json.bind.annotation.JsonbDateFormat;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import se.ifmo.ru.dto.request.CoordinatesDto;
import se.ifmo.ru.enums.TicketType;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TicketResponseDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private Long id;

    @Valid
    private String name;

    @Valid
    private CoordinatesDto coordinates;

    @JsonbDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
    private Date creationDate;

    private Float price;
    private TicketType type;
    private PersonResponseDto person;
    private Long eventId;
}
