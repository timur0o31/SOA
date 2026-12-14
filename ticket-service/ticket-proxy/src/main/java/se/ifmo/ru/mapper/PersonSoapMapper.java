package se.ifmo.ru.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import se.ifmo.ru.dto.request.PersonCreateDto;
import se.ifmo.ru.dto.request.PersonInputDto;
import se.ifmo.ru.dto.request.PersonSearchFilterDto;
import se.ifmo.ru.dto.request.SortDto;
import se.ifmo.ru.dto.response.PersonResponseDto;
import se.ifmo.ru.dto.response.ResponsePaginationDto;
import se.ifmo.ru.soap.person.PersonPageResponse;

import java.util.List;

@Mapper(componentModel = "jakarta-cdi", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface PersonSoapMapper {
    se.ifmo.ru.soap.person.PersonCreateDto toSoap(PersonCreateDto dto);
    se.ifmo.ru.soap.person.PersonInputDto toSoap(PersonInputDto dto);
    se.ifmo.ru.soap.person.PersonSearchFilterDto toSoap(PersonSearchFilterDto filter);
    List<se.ifmo.ru.soap.person.SortDto> toSoap(List<SortDto> sort);

    PersonResponseDto toRest(se.ifmo.ru.soap.person.PersonResponseDto person);

    default ResponsePaginationDto<PersonResponseDto> toRest(PersonPageResponse page) {
        return new ResponsePaginationDto<>(
                page.getContent().stream().map(this::toRest).toList(),
                page.getPage(), page.getSize(), page.getTotalElements(), page.getTotalPages(),
                page.isHasNext(), page.isHasPrevious());
    }
}
