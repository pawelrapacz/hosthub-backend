package pl.hosthub.backend.user;

public record UserRequest(String username, String password, String name, UserRole role) {
}
