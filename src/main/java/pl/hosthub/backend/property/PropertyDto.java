package pl.hosthub.backend.property;

import java.math.BigDecimal;

public record PropertyDto(Long id, String name, String description, String equipment, String cleaningChecklist,
                          BigDecimal basePrice, String address, Short maxGuests, Short roomCount, Short minNights,
                          Short maxNights, Boolean active) {
}
