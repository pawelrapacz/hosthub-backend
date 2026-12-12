package pl.hosthub.backend.user;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto toDto(User user);
    User toEntity(UserRequest request);
    void updateEntity(UserRequest userRequest, @MappingTarget User user);
}
