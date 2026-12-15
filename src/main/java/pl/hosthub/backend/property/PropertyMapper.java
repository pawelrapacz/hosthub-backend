package pl.hosthub.backend.property;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import pl.hosthub.backend.offers.OfferDto;

@Mapper(componentModel = "spring")
public interface PropertyMapper {
    PropertyDto toDto(Property property);

    @Mapping(source = "property.id", target = "propertyId")
    OfferDto toOfferDto(Property property);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "active", defaultValue = "true")
    Property toEntity(PropertyRequest request);

    // brak "active" w żądaniu = zostaje dotychczasowa wartość
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "active", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(PropertyRequest request, @MappingTarget Property property);
}
