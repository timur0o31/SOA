package se.ifmo.ru.mapper;

import org.mapstruct.Mapper;
import se.ifmo.ru.dto.request.PersonCreateDto;
import se.ifmo.ru.dto.request.PersonInputDto;
import se.ifmo.ru.dto.request.PersonSearchFilterDto;
import se.ifmo.ru.dto.request.SortDto;
import se.ifmo.ru.dto.response.PersonResponseDto;
import se.ifmo.ru.dto.response.ResponsePaginationDto;
import se.ifmo.ru.soap.person.PersonPageResponse;
import se.ifmo.ru.soap.person.SoapPersonCreateDto;
import se.ifmo.ru.soap.person.SoapPersonInputDto;
import se.ifmo.ru.soap.person.SoapPersonResponseDto;
import se.ifmo.ru.soap.person.SoapPersonSearchFilterDto;
import se.ifmo.ru.soap.person.SoapSortDto;

import java.util.List;

import static org.mapstruct.ReportingPolicy.ERROR;

@Mapper(componentModel = "jakarta-cdi", unmappedTargetPolicy = ERROR)
public interface PersonSoapMapper {
    SoapPersonCreateDto toSoap(PersonCreateDto dto);
    SoapPersonInputDto toSoap(PersonInputDto dto);
    SoapPersonSearchFilterDto toSoap(PersonSearchFilterDto filter);
    List<SoapSortDto> toSoap(List<SortDto> sort);

    PersonResponseDto toRest(SoapPersonResponseDto person);

    default ResponsePaginationDto<PersonResponseDto> toRest(PersonPageResponse page) {
        return new ResponsePaginationDto<>(
                page.getContent().stream().map(this::toRest).toList(),
                page.getPage(), page.getSize(), page.getTotalElements(), page.getTotalPages(),
                page.isHasNext(), page.isHasPrevious());
    }
}
