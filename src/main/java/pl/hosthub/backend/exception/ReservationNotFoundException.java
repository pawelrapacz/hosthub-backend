package pl.hosthub.backend.exception;

public class ReservationNotFoundException extends RuntimeException {

    public ReservationNotFoundException(Long id) {
        super("Reservation not found of id: " + id);
    }

}
