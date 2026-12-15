package se.ifmo.ru.mapper;

import jakarta.xml.bind.JAXBElement;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import se.ifmo.ru.dto.request.SortDto;
import se.ifmo.ru.dto.request.TicketCreateDto;
import se.ifmo.ru.dto.request.TicketSearchFilterDto;
import se.ifmo.ru.dto.request.TicketUpdateDto;
import se.ifmo.ru.dto.response.ResponsePaginationDto;
import se.ifmo.ru.dto.response.TicketResponseDto;
import se.ifmo.ru.soap.ticket.ObjectFactory;
import se.ifmo.ru.soap.ticket.SoapSortDto;
import se.ifmo.ru.soap.ticket.SoapTicketCreateDto;
import se.ifmo.ru.soap.ticket.SoapTicketResponseDto;
import se.ifmo.ru.soap.ticket.SoapTicketSearchFilterDto;
import se.ifmo.ru.soap.ticket.SoapTicketUpdateDto;
import se.ifmo.ru.soap.ticket.TicketPageResponse;
import se.ifmo.ru.soap.ticket.TicketType;

import java.time.OffsetDateTime;
import java.util.List;

import static org.mapstruct.ReportingPolicy.ERROR;

@Mapper(componentModel = "jakarta-cdi", unmappedTargetPolicy = ERROR)
public interface TicketSoapMapper {
    SoapTicketCreateDto toSoap(TicketCreateDto dto);
    SoapTicketUpdateDto toSoap(TicketUpdateDto dto);
    List<SoapSortDto> toSoap(List<SortDto> sort);

    @Mapping(target = "type", source = "filter")
    SoapTicketSearchFilterDto toSoap(TicketSearchFilterDto filter);

    default String toSoap(OffsetDateTime value) {
        return value == null ? null : value.toString();
    }

    default JAXBElement<TicketType> typeElement(TicketSearchFilterDto filter) {
        // Absent means no restriction. An explicit nil selects tickets without a type.
        if (!filter.isTypeSpecified()) {
            return null;
        }
        TicketType type = filter.getType() == null ? null : TicketType.valueOf(filter.getType().name());
        return new ObjectFactory().createSoapTicketSearchFilterDtoType(type);
    }

    TicketResponseDto toRest(SoapTicketResponseDto ticket);

    default ResponsePaginationDto<TicketResponseDto> toRest(TicketPageResponse page) {
        return new ResponsePaginationDto<>(
                page.getContent().stream().map(this::toRest).toList(),
                page.getPage(), page.getSize(), page.getTotalElements(), page.getTotalPages(),
                page.isHasNext(), page.isHasPrevious());
    }
}
