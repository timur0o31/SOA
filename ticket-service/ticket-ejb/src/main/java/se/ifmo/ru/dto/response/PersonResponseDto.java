package se.ifmo.ru.dto.response;

import jakarta.validation.Valid;
import lombok.Value;
import se.ifmo.ru.dto.request.LocationDto;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

@Value
public class PersonResponseDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    Long id;

    @Valid
    LocalDate birthday;

    @Valid
    Integer weight;

    @Valid
    LocationDto location;
}
