package se.ifmo.ru.soapService;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import se.ifmo.ru.dto.request.PersonCreateDto;
import se.ifmo.ru.dto.request.PersonInputDto;
import se.ifmo.ru.dto.request.PersonSearchFilterDto;
import se.ifmo.ru.dto.request.SortDto;
import se.ifmo.ru.dto.response.PersonResponseDto;
import se.ifmo.ru.dto.PersonPageResponse;
import se.ifmo.ru.exceptions.ServiceException;

import java.util.List;

@WebService
public interface PersonSoapService {

    @WebMethod
    PersonPageResponse getPersons(Long page, Integer size) throws ServiceException;

    @WebMethod
    PersonResponseDto getPersonById(Long id) throws ServiceException;

    @WebMethod
    PersonResponseDto createPerson(PersonCreateDto dto) throws ServiceException;

    @WebMethod
    PersonResponseDto updatePerson(Long id, PersonInputDto dto) throws ServiceException;

    @WebMethod
    void deletePerson(Long id) throws ServiceException;

    @WebMethod
    PersonPageResponse searchPerson(
            PersonSearchFilterDto filter, Long page, Long size, List<SortDto> sort
    ) throws ServiceException;
}
