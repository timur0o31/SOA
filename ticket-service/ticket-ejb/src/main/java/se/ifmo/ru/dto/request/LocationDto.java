package se.ifmo.ru.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serial;
import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LocationDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    @NotNull
    private Integer x;

    @NotNull
    private Integer y;

    @NotNull
    @Size(min = 1, max = 255, message = "Название локации должно содержать от {min} до {max} символов")
    private String name;
}
