package pl.hosthub.backend.exception;

public class PropertyNotFoundException extends ResourceNotFoundException {

    public PropertyNotFoundException(Long id) {
        super("Property not found with id: " + id);
    }

}
