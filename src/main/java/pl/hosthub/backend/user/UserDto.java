package pl.hosthub.backend.user;

public record UserDto(Long id, String username, String name, UserRole role) {
}
