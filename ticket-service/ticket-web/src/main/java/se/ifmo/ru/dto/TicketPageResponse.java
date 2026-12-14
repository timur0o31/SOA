package se.ifmo.ru.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import se.ifmo.ru.dto.response.ResponsePaginationDto;
import se.ifmo.ru.dto.response.TicketResponseDto;

import java.util.List;

@Data
@NoArgsConstructor
public class TicketPageResponse {

    private List<TicketResponseDto> content;
    private Long page;
    private Long size;
    private long totalElements;
    private long totalPages;
    private boolean hasNext;
    private boolean hasPrevious;

    public TicketPageResponse(ResponsePaginationDto<TicketResponseDto> dto) {
        this.content = dto.getContent();
        this.page = dto.getPage();
        this.size = dto.getSize();
        this.totalElements = dto.getTotalElements();
        this.totalPages = dto.getTotalPages();
        this.hasNext = dto.isHasNext();
        this.hasPrevious = dto.isHasPrevious();
    }
}
