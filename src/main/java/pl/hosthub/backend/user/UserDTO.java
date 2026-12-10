package pl.hosthub.backend.user;

public record UserDTO(Long id, String username, String name, String role) {

    public UserDTO(User user) {
        this(user.getId(), user.getUsername(), user.getName(), user.getRole());
    }

}
