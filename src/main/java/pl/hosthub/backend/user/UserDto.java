package pl.hosthub.backend.user;

public record UserDto(Long id, String username, String name, UserRole role) {

    public UserDto(User user) {
        this(user.getId(), user.getUsername(), user.getName(), user.getRole());
    }

}
