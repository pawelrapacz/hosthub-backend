package pl.hosthub.backend.offers;

import java.math.BigDecimal;

public record OfferDto(Long propertyId, String name, String description, String equipment,
                          BigDecimal basePrice, String address, Short maxGuests, Short roomCount, Short minNights,
                          Short maxNights) {
}

