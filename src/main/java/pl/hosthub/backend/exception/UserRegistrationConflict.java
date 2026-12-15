package pl.hosthub.backend.exception;

public class UserRegistrationConflict extends RuntimeException {

    public UserRegistrationConflict(String message) {
        super(message);
    }

}
