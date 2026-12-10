package pl.hosthub.backend.property;

import java.math.BigDecimal;

public record PropertyDTO(Long id, String name, String description, String equipment, String cleaningChecklist,
                          BigDecimal basePrice, String address, Short maxGuests, Short roomCount, Short minNights,
                          Short maxNights, Boolean active) {

    public PropertyDTO(Property property) {
        this(property.getId(), property.getName(), property.getDescription(), property.getEquipment(),
                property.getCleaningChecklist(), property.getBasePrice(), property.getAddress(),
                property.getMaxGuests(), property.getRoomCount(), property.getMinNights(), property.getMaxNights(),
                property.getActive());
    }

}
