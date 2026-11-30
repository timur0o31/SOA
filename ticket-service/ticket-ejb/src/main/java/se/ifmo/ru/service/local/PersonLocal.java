package se.ifmo.ru.service.local;

import jakarta.ejb.Local;
import se.ifmo.ru.dto.request.PersonCreateDto;
import se.ifmo.ru.model.Person;

@Local
public interface PersonLocal {
    Person getPersonById(Long personId);
    Person getPersonByIdSerializable(Long personId);
    Person savePersonEntity(PersonCreateDto personCreateDto);
}
