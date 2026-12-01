package se.ifmo.ru.service.stateless;

import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import se.ifmo.ru.service.local.PersonLocal;
import se.ifmo.ru.service.remote.TicketRemote;
import se.ifmo.ru.utils.SearchValidation;
import java.util.Set;
import jakarta.data.Sort;
import jakarta.data.page.PageRequest;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import se.ifmo.ru.dto.request.*;
import se.ifmo.ru.error.RequestValidationException;
import se.ifmo.ru.error.ResourceNotFoundException;
import se.ifmo.ru.dto.response.ResponsePaginationDto;
import se.ifmo.ru.dto.response.TicketResponseDto;
import se.ifmo.ru.mapper.TicketMapper;
import se.ifmo.ru.model.Person;
import se.ifmo.ru.model.Ticket;
import se.ifmo.ru.repository.TicketRepository;


import java.util.ArrayList;
import java.util.List;
@Slf4j
@Stateless
public class TicketService implements TicketRemote {
    @Inject
    private TicketStatisticsService ticketStatisticsService;
    @Inject
    private PersonLocal personService;
    @Inject
    private TicketRepository ticketRepository;
    @Inject
    private TicketMapper ticketMapper;

    public TicketResponseDto findById(Long ticketId) {
        log.info("Поиск билета: ticketId={}", ticketId);
        Ticket ticket = ticketRepository.findById(ticketId);
        return ticketMapper.toTicketResponseDto(ticket);
    }

    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    public TicketResponseDto saveTicket(TicketCreateDto ticketCreateDto) {
        log.info("Создание билета: eventId={}", ticketCreateDto.getEventId());
        Person person = parsePerson(ticketCreateDto.getPersonId(), ticketCreateDto.getPerson());
        Ticket ticket = ticketMapper.toTicket(ticketCreateDto);
        ticket.setPerson(person);
        ticketRepository.save(ticket);
        log.info("Запрос на создание билета выполнен: ticketId={}, eventId={}", ticket.getId(), ticket.getEventId());
        return ticketMapper.toTicketResponseDto(ticket);
    }

    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    public TicketResponseDto sellWithDiscount(long ticketId, long personId, float discount) {
        log.info("Продажа билета со скидкой: ticketId={}, personId={}, скидка={}", ticketId, personId, discount);
        Ticket ticket = ticketRepository.findByIdSerializable(ticketId);
        float price = (float) Math.max(1, ticket.getPrice() * (1 - discount / 100.0));
        Person person = personService.getPersonByIdSerializable(personId);
        Ticket sellTicket = new Ticket();
        sellTicket.setName(ticket.getName());
        sellTicket.setCoordinates(ticket.getCoordinates());
        sellTicket.setPrice(price);
        sellTicket.setType(ticket.getType());
        sellTicket.setPerson(person);
        sellTicket.setEventId(ticket.getEventId());
        ticketRepository.saveSerializable(sellTicket);
        return ticketMapper.toTicketResponseDto(sellTicket);
    }

    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    public void deleteTicketById(Long ticketId){
        log.info("Удаление билета: ticketId={}", ticketId);
        ticketRepository.deleteById(ticketId);
        log.info("Запрос на удаление билета выполнен: ticketId={}", ticketId);
    }

    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    public TicketResponseDto updateTicket(Long ticketId, TicketUpdateDto ticketCreateDto) {
        log.info("Обновление билета: ticketId={}", ticketId);
        Ticket ticket = ticketRepository.findById(ticketId);
        Person person = parsePerson(null, ticketCreateDto.getPerson());
        ticketMapper.updateTicket(ticketCreateDto, ticket);
        ticket.setPerson(person);
        ticketRepository.update(ticket);
        log.info("Запрос на обновление билета выполнен: ticketId={}", ticketId);
        return ticketMapper.toTicketResponseDto(ticket);
    }

    private Person parsePerson(Long personId, PersonInputDto personDto) {
        if (personId == null && personDto == null)
            throw new RequestValidationException("person", "Укажите personId или person");
        if (personId != null && personDto != null)
            throw new RequestValidationException("person", "Нельзя одновременно указывать personId и person");
        if (personId != null)
            return personService.getPersonById(personId);
        if(personDto.getId()!=null)
            return personService.getPersonById(personDto.getId());
        return personService.savePersonEntity(personDto.toCreate());
    }

    public Long countByPerson(Long personId) {
        return ticketStatisticsService.countByPerson(personId);
    }
    public Double getSum(){
        return ticketStatisticsService.getSum();
    }
    public Double getAvg(){
        return ticketStatisticsService.getAvg();
    }

    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public ResponsePaginationDto<TicketResponseDto> search(SearchDto<TicketSearchFilterDto> dto) {
        log.info("Поиск билетов: страница={}, размер={}", dto.getPage(), dto.getSize());
        SearchValidation.validateSorts(dto.getSort(), Set.of("id", "name", "coordinates.x", "coordinates.y", "creationDate", "price", "type", "person.birthday", "person.weight", "person.location.x", "person.location.y", "person.location.name", "eventId"));
        List<Sort<Ticket>> sorts = new ArrayList<>();
        if (dto.getSort() != null) {
            for (SortDto s : dto.getSort()) {
                String path = s.getField();
                if ("DESC".equalsIgnoreCase(s.getDirection())) {
                    sorts.add(Sort.desc(path));
                } else {
                    sorts.add(Sort.asc(path));
                }
            }
        }
        if (sorts.stream().noneMatch(sort -> sort.property().equals("id"))) {
            sorts.add(Sort.asc("id"));
        }
        TicketSearchFilterDto filter = dto.getFilter();
        long totalCount = ticketRepository.count(filter);
        long totalPages = totalCount / dto.getSize();
        if (totalCount % dto.getSize() != 0) {
            totalPages++;
        }
        List<TicketResponseDto> content;
        if (dto.getPage() >= totalPages) {
            content = List.of();
        } else {
            PageRequest pageRequest = PageRequest.ofPage(dto.getPage() + 1).size(dto.getSize().intValue());
            content = ticketRepository.search(filter, pageRequest, sorts)
                    .stream()
                    .map(ticketMapper::toTicketResponseDto)
                    .toList();
        }
        return ResponsePaginationDto.ans(content, dto.getPage(), dto.getSize(), totalCount);
    }

    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public ResponsePaginationDto<TicketResponseDto> getTickets(Long page, Integer size) {
        return search(new SearchDto<TicketSearchFilterDto>(null, page, (long) size, null));
    }

    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    public void cancelEvent(Long eventId) {
        log.info("Начало удаления билетов по eventId={}", eventId);
        int deleted = ticketRepository.deleteByEventIdSerializable(eventId);
        log.info("Запрос на удаление билетов выполнен: eventId={}, количество={}", eventId, deleted);
        if (deleted == 0) {
            throw new ResourceNotFoundException("Билеты на событие не найдены");
        }
    }

}// заменить consul,haproxy эквивалентом из kubernetes
