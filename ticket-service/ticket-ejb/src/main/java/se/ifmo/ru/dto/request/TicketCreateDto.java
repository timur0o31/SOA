package se.ifmo.ru.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import se.ifmo.ru.enums.TicketType;
import java.io.Serial;
import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TicketCreateDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    @NotNull
    @Size(min = 1, max = 255, message = "Название билета должно содержать от {min} до {max} символов")
    private String name;

    @NotNull
    @Valid
    private CoordinatesDto coordinates;

    @NotNull
    @Positive
    private Float price;

    private TicketType type;

    @Positive
    private Long personId;

    @Valid
    private PersonInputDto person;

    @NotNull
    @Positive
    private Long eventId;
}
