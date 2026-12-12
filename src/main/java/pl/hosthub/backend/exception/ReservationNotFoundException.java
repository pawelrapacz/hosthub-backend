package pl.hosthub.backend.exception;

public class ReservationNotFoundException extends ResourceNotFoundException {

    public ReservationNotFoundException(Long id) {
        super("Reservation not found of id: " + id);
    }

}
