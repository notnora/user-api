package no.hobby.nora.userapi.advice;

import lombok.extern.slf4j.Slf4j;
import no.hobby.nora.userapi.exception.CountyNotFoundException;
import no.hobby.nora.userapi.exception.InvalidCountyNumberException;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Order(1)
@Slf4j
public class KartverketContollerAdvice {

    @ExceptionHandler(CountyNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleCountyNotFoundException(CountyNotFoundException ex) {
        log.info("{}: {}", ex.getClass(), ex.getMessage());
        return ex.getMessage();
    }

    @ExceptionHandler(InvalidCountyNumberException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleInvalidCountyNumberException(InvalidCountyNumberException ex) {
        log.error("{}: {}", ex.getClass(), ex.getMessage());
        return ex.getMessage();
    }
}
