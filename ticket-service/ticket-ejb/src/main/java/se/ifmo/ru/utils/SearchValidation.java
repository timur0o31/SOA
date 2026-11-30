package se.ifmo.ru.utils;

import se.ifmo.ru.dto.request.SortDto;
import se.ifmo.ru.error.RequestValidationException;
import java.util.List;
import java.util.Set;

public final class SearchValidation {

    public static void validateSorts(List<SortDto> sorts, Set<String> allowedFields) {
        if (sorts == null) return;
        for (SortDto sort : sorts) {
            if (sort == null || sort.getField() == null || !allowedFields.contains(sort.getField())) {
                throw new RequestValidationException("sort.field", "Неизвестное поле сортировки");
            }
        }
    }
}
