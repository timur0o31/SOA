package se.ifmo.ru.mapper;

import jakarta.xml.bind.JAXBElement;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import se.ifmo.ru.dto.request.SortDto;
import se.ifmo.ru.dto.request.TicketCreateDto;
import se.ifmo.ru.dto.request.TicketSearchFilterDto;
import se.ifmo.ru.dto.request.TicketUpdateDto;
import se.ifmo.ru.dto.response.ResponsePaginationDto;
import se.ifmo.ru.dto.response.TicketResponseDto;
import se.ifmo.ru.soap.ticket.ObjectFactory;
import se.ifmo.ru.soap.ticket.TicketPageResponse;
import se.ifmo.ru.soap.ticket.TicketType;

import java.time.OffsetDateTime;
import java.util.List;

@Mapper(componentModel = "jakarta-cdi", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface TicketSoapMapper {
    se.ifmo.ru.soap.ticket.TicketCreateDto toSoap(TicketCreateDto dto);
    se.ifmo.ru.soap.ticket.TicketUpdateDto toSoap(TicketUpdateDto dto);
    List<se.ifmo.ru.soap.ticket.SortDto> toSoap(List<SortDto> sort);

    @Mapping(target = "type", source = "filter")
    se.ifmo.ru.soap.ticket.TicketSearchFilterDto toSoap(TicketSearchFilterDto filter);

    default String toSoap(OffsetDateTime value) {
        return value == null ? null : value.toString();
    }

    default JAXBElement<TicketType> typeElement(TicketSearchFilterDto filter) {
        // Absent means no restriction. An explicit nil selects tickets without a type.
        if (!filter.isTypeSpecified()) {
            return null;
        }
        TicketType type = filter.getType() == null ? null : TicketType.valueOf(filter.getType().name());
        return new ObjectFactory().createTicketSearchFilterDtoType(type);
    }

    TicketResponseDto toRest(se.ifmo.ru.soap.ticket.TicketResponseDto ticket);

    default ResponsePaginationDto<TicketResponseDto> toRest(TicketPageResponse page) {
        return new ResponsePaginationDto<>(
                page.getContent().stream().map(this::toRest).toList(),
                page.getPage(), page.getSize(), page.getTotalElements(), page.getTotalPages(),
                page.isHasNext(), page.isHasPrevious());
    }
}
