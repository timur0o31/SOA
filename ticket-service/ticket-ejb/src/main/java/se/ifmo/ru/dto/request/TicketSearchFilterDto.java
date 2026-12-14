package se.ifmo.ru.dto.request;

import jakarta.json.bind.annotation.JsonbTransient;
import jakarta.validation.constraints.*;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlTransient;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import lombok.Data;
import se.ifmo.ru.enums.TicketType;
import se.ifmo.ru.utils.LocalDateAdapter;
import se.ifmo.ru.utils.OffsetDateTimeAdapter;
import se.ifmo.ru.validation.ValidTicketsSearchRanges;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;

@Data
@ValidTicketsSearchRanges
@XmlAccessorType(XmlAccessType.FIELD)
public class TicketSearchFilterDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    @Positive private Long id;
    @Size(min = 1) private String nameContains;
    @DecimalMin(value = "-495", inclusive = false)
    @Digits(integer = 309, fraction = 3, message = "Допустимо не более 3 знаков после точки")
    private BigDecimal coordinatesXFrom;
    @DecimalMin(value = "-495", inclusive = false)
    @Digits(integer = 309, fraction = 3, message = "Допустимо не более 3 знаков после точки")
    private BigDecimal coordinatesXTo;
    @Min(-262) private Integer coordinatesYFrom;
    @Min(-262) private Integer coordinatesYTo;
    @XmlJavaTypeAdapter(OffsetDateTimeAdapter.class)
    private OffsetDateTime creationDateFrom;
    @XmlJavaTypeAdapter(OffsetDateTimeAdapter.class)
    private OffsetDateTime creationDateTo;
    @Positive private Float priceFrom;
    @Positive private Float priceTo;
    @XmlTransient
    private TicketType type;
    @XmlJavaTypeAdapter(LocalDateAdapter.class)
    private LocalDate personBirthday;
    @XmlJavaTypeAdapter(LocalDateAdapter.class)
    private LocalDate personBirthdayFrom;
    @XmlJavaTypeAdapter(LocalDateAdapter.class)
    private LocalDate personBirthdayTo;
    @Positive private Integer personWeight;
    @Positive private Integer personWeightFrom;
    @Positive private Integer personWeightTo;
    private Integer personLocationX;
    private Integer personLocationY;
    private String personLocationNameContains;
    @Positive private Long eventId;

    @JsonbTransient
    @XmlTransient
    private boolean typeSpecified;
    @XmlElement(name="type", nillable=true)
    public void setType(TicketType type) {
        this.type = type;
        this.typeSpecified = true;
    }
}
