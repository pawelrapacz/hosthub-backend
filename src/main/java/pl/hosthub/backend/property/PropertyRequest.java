package pl.hosthub.backend.property;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record PropertyRequest(
        @NotBlank @Size(max = 255) String name,
        @NotBlank @Size(max = 255) String description,
        @Size(max = 255) String equipment,
        @Size(max = 255) String cleaningChecklist,
        @NotNull @Positive @Digits(integer = 8, fraction = 2) BigDecimal basePrice,
        @NotBlank @Size(max = 255) String address,
        @NotNull @Positive Short maxGuests,
        @Positive Short roomCount,
        @NotNull @Positive Short minNights,
        @Positive Short maxNights,
        Boolean active) {

    @AssertTrue(message = "maxNights can't be lower than minNights")
    public boolean isNightsRangeValid() {
        return minNights == null || maxNights == null || maxNights >= minNights;
    }
}
