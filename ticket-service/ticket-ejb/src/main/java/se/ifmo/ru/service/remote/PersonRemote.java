package se.ifmo.ru.service.remote;

import jakarta.ejb.Remote;
import se.ifmo.ru.dto.request.PersonCreateDto;
import se.ifmo.ru.dto.request.PersonSearchFilterDto;
import se.ifmo.ru.dto.request.SearchDto;
import se.ifmo.ru.dto.response.PersonResponseDto;
import se.ifmo.ru.dto.response.ResponsePaginationDto;

@Remote
public interface PersonRemote {
    PersonResponseDto findById(Long personId);
    PersonResponseDto savePerson(PersonCreateDto personCreateDto);
    void deletePersonById(Long personId);
    PersonResponseDto updatePerson(Long personId, PersonCreateDto personCreateDto);
    ResponsePaginationDto<PersonResponseDto> search(SearchDto<PersonSearchFilterDto> requestDto);
    ResponsePaginationDto<PersonResponseDto> getPersons(long page, int size);
}
