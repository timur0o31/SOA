package se.ifmo.ru.exceptions;

import se.ifmo.ru.error.ApplicationException;

import java.util.function.Supplier;

public final class SoapErrorHandler {

    private SoapErrorHandler() {
    }

    public static <T> T execute(Supplier<T> action) throws ServiceException {
        try {
            return action.get();
        } catch (ApplicationException e) {
            ServiceErrorResponse fault = new ServiceErrorResponse(e.status().getStatusCode(), e.getMessage());
            throw new ServiceException(e.getMessage(), fault, e);
        }
    }

    public static void execute(Runnable action) throws ServiceException {
        execute(() -> {
            action.run();
            return null;
        });

    }
}
