package pl.hosthub.backend.exception;

public class PropertyNotFoudException extends RuntimeException {

    public PropertyNotFoudException(Long id) {
        super("Property not found with id: " + id);
    }

}
