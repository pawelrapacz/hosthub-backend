package pl.hosthub.backend.reservation;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pl.hosthub.backend.property.PropertyMapper;

@Mapper(componentModel = "spring", uses = PropertyMapper.class)
public interface ReservationMapper {
    @Mapping(source = "user.id", target = "userId")
    @Mapping(source = "property.id", target = "propertyId")
    ReservationDto toDto(Reservation reservation);

    @Mapping(source = "user.id", target = "userId")
    @Mapping(source = "property", target = "offer")
    UserReservationDto toUserDto(Reservation reservation);
}
