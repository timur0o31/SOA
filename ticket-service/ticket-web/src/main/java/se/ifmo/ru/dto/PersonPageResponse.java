package se.ifmo.ru.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import se.ifmo.ru.dto.response.PersonResponseDto;
import se.ifmo.ru.dto.response.ResponsePaginationDto;

import java.util.List;

@Data
@NoArgsConstructor
public class PersonPageResponse {

    private List<PersonResponseDto> content;
    private Long page;
    private Long size;
    private long totalElements;
    private long totalPages;
    private boolean hasNext;
    private boolean hasPrevious;

    public PersonPageResponse(ResponsePaginationDto<PersonResponseDto> dto) {
        this.content = dto.getContent();
        this.page = dto.getPage();
        this.size = dto.getSize();
        this.totalElements = dto.getTotalElements();
        this.totalPages = dto.getTotalPages();
        this.hasNext = dto.isHasNext();
        this.hasPrevious = dto.isHasPrevious();
    }
}
