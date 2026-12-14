package se.ifmo.ru.dto.request;

import jakarta.validation.constraints.Positive;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import lombok.Data;
import se.ifmo.ru.utils.LocalDateAdapter;
import se.ifmo.ru.validation.ValidPersonSearchRanges;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

@Data
@ValidPersonSearchRanges
@XmlAccessorType(XmlAccessType.FIELD)
public class PersonSearchFilterDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    @Positive private Long id;

    @XmlJavaTypeAdapter(LocalDateAdapter.class)
    private LocalDate birthday;
    @XmlJavaTypeAdapter(LocalDateAdapter.class)
    private LocalDate birthdayFrom;
    @XmlJavaTypeAdapter(LocalDateAdapter.class)
    private LocalDate birthdayTo;
    @Positive private Integer weight;
    @Positive private Integer weightFrom;
    @Positive private Integer weightTo;
    private Integer locationX;
    private Integer locationY;
    private String locationNameContains;
}
