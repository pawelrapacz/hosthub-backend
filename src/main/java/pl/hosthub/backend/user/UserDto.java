package pl.hosthub.backend.user;

public record UserDto(Long id, String username, String name, String lastname, String email, UserRole role) {
}
