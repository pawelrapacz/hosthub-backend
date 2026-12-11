package pl.hosthub.backend.reservation;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ReservationMapper {
    @Mapping(source = "user.id", target = "userId")
    @Mapping(source = "property.id", target = "propertyId")
    ReservationDto toDto(Reservation reservation);
}
