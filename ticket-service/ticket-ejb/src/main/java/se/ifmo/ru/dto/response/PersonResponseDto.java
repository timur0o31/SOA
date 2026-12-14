package se.ifmo.ru.dto.response;

import jakarta.validation.Valid;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import se.ifmo.ru.dto.request.LocationDto;
import se.ifmo.ru.utils.LocalDateAdapter;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlAccessorType(XmlAccessType.FIELD)
public class PersonResponseDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private Long id;

    @Valid
    @XmlJavaTypeAdapter(LocalDateAdapter.class)
    private LocalDate birthday;

    @Valid
    private Integer weight;

    @Valid
    private LocationDto location;
}
