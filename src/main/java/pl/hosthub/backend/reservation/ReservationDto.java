package pl.hosthub.backend.reservation;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ReservationDto(Long id, Long userId, Long propertyId, LocalDate beginDate, LocalDate endDate,
                             Short guestCount, ReservationStatus status, BigDecimal price) {

    public ReservationDto(Reservation reservation) {
        this(reservation.getId(), reservation.getUser().getId(), reservation.getProperty().getId(),
                reservation.getBeginDate(), reservation.getEndDate(), reservation.getGuestCount(),
                reservation.getStatus(), reservation.getPrice());
    }

}
