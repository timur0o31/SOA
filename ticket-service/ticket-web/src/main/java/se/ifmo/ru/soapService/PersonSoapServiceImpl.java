package se.ifmo.ru.soapService;

import jakarta.inject.Inject;
import jakarta.jws.WebService;
import se.ifmo.ru.dto.request.PersonCreateDto;
import se.ifmo.ru.dto.request.PersonInputDto;
import se.ifmo.ru.dto.request.PersonSearchFilterDto;
import se.ifmo.ru.dto.request.SearchDto;
import se.ifmo.ru.dto.request.SortDto;
import se.ifmo.ru.dto.response.PersonResponseDto;
import se.ifmo.ru.serviceAdapter.PersonServiceAdapter;
import se.ifmo.ru.dto.PersonPageResponse;
import se.ifmo.ru.exceptions.ServiceException;

import java.util.List;

import static se.ifmo.ru.exceptions.SoapErrorHandler.execute;

@WebService(endpointInterface = "se.ifmo.ru.soapService.PersonSoapService")
public class PersonSoapServiceImpl implements PersonSoapService {

    @Inject
    private PersonServiceAdapter personService;

    public PersonPageResponse getPersons(Long page, Integer size) throws ServiceException {
        return execute(() -> new PersonPageResponse(
                personService.getPersons(page == null ? 0L : page, size == null ? 20 : size)
        ));
    }

    public PersonResponseDto getPersonById(Long id) throws ServiceException {
        return execute(() -> personService.findById(id));
    }

    public PersonResponseDto createPerson(PersonCreateDto dto) throws ServiceException {
        return execute(() -> personService.savePerson(dto));
    }

    public PersonResponseDto updatePerson(Long id, PersonInputDto dto) throws ServiceException {
        return execute(() -> personService.updatePerson(id, dto.toCreate()));
    }

    public void deletePerson(Long id) throws ServiceException {
        execute(() -> personService.deletePersonById(id));
    }

    public PersonPageResponse searchPerson(
            PersonSearchFilterDto filter, Long page, Long size, List<SortDto> sort
    ) throws ServiceException {
        SearchDto<PersonSearchFilterDto> dto = new SearchDto<>(
                filter, page == null ? 0L : page, size == null ? 20L : size, sort
        );
        return execute(() -> new PersonPageResponse(personService.search(dto)));
    }
}
