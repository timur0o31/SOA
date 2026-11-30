package se.ifmo.ru.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PersonInputDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    @Positive
    private Long id;

    @NotNull
    private LocalDate birthday;

    @Positive
    private Integer weight;

    @NotNull
    @Valid
    private LocationDto location;

    public PersonCreateDto toCreate() {
        return new PersonCreateDto(birthday, weight, location);
    }
}
