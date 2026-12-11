package pl.hosthub.backend.property;

import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PropertyMapper {
    PropertyDto toDto(Property property);
}
