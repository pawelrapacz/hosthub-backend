package pl.hosthub.backend.reservation;

import pl.hosthub.backend.offers.OfferDto;
import pl.hosthub.backend.property.PropertyDto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record UserReservationDto(Long id, Long userId, LocalDate beginDate, LocalDate endDate,
                             Short guestCount, ReservationStatus status, BigDecimal price, OfferDto offer) {
}
