package pl.hosthub.backend.reservation;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ReservationDTO(Long id, Long userId, Long propertyId, LocalDate beginDate, LocalDate endDate,
                             Short guestCount, ReservationStatus status, BigDecimal price) {

    public ReservationDTO(Reservation reservation) {
        this(reservation.getId(), reservation.getUser().getId(), reservation.getProperty().getId(),
                reservation.getBeginDate(), reservation.getEndDate(), reservation.getGuestCount(),
                reservation.getStatus(), reservation.getPrice());
    }

}
