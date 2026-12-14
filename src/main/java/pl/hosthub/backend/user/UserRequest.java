package pl.hosthub.backend.user;

public record UserRequest(String username, String password, String name, String lastname, String email, UserRole role) {
}
