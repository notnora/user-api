package no.hobby.nora.userapi.exception;

public class CountyNotFoundException extends RuntimeException {
    public CountyNotFoundException(String message) {
        super(message);
    }
}
