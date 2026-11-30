package se.ifmo.ru.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serial;
import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SortDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    @NotNull
    private String field;

    @NotNull
    @Pattern(regexp = "ASC|DESC")
    private String direction;
}
