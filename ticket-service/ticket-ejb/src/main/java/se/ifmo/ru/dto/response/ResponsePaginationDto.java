package se.ifmo.ru.dto.response;

import lombok.Value;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

@Value
public class ResponsePaginationDto<T> implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    List<T> content;
    Long page;
    Long size;
    long totalElements;
    long totalPages;
    boolean hasNext;
    boolean hasPrevious;

    public static <T> ResponsePaginationDto<T> ans(List<T> content, Long page, Long size, long totalElements) {
        long totalPages = totalElements / size;
        if (totalElements % size != 0) {
            totalPages++;
        }
        return new ResponsePaginationDto<>(content, page, size, totalElements,
                totalPages, page < totalPages - 1, page > 0);
    }
}
