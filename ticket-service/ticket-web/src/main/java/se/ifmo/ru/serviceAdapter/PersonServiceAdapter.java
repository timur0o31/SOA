package se.ifmo.ru.serviceAdapter;

import jakarta.ejb.EJB;
import jakarta.enterprise.context.ApplicationScoped;
import se.ifmo.ru.dto.request.PersonCreateDto;
import se.ifmo.ru.dto.request.PersonSearchFilterDto;
import se.ifmo.ru.dto.request.SearchDto;
import se.ifmo.ru.dto.response.PersonResponseDto;
import se.ifmo.ru.dto.response.ResponsePaginationDto;
import se.ifmo.ru.service.remote.PersonRemote;
@ApplicationScoped
public class PersonServiceAdapter {
    @EJB(lookup = "java:global/ticket_ejb-1.0-SNAPSHOT/PersonService!se.ifmo.ru.service.remote.PersonRemote")
    private PersonRemote personRemote;
    public PersonResponseDto findById(Long personId) {
        return personRemote.findById(personId);
    }

    public PersonResponseDto savePerson(PersonCreateDto dto) {
        return personRemote.savePerson(dto);
    }

    public void deletePersonById(Long personId) {
        personRemote.deletePersonById(personId);
    }

    public PersonResponseDto updatePerson(Long personId, PersonCreateDto dto) {
        return personRemote.updatePerson(personId, dto);
    }

    public ResponsePaginationDto<PersonResponseDto> search(SearchDto<PersonSearchFilterDto> dto) {
        return personRemote.search(dto);
    }

    public ResponsePaginationDto<PersonResponseDto> getPersons(long page, int size) {
        return personRemote.getPersons(page, size);
    }
}
