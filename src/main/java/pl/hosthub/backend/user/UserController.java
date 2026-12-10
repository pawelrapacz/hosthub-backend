package pl.hosthub.backend.user;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import pl.hosthub.backend.Greeting;

@RestController
@RequiredArgsConstructor
class UserController {

    @GetMapping("/users")
    List<UserDTO> getUsers() {
        return userService.getUsers();
    }

    @GetMapping("/user/{id}")
    UserDTO getUserById(@PathVariable("id") Long id) {
        return userService.getUserById(id);
    }

    @GetMapping("/user/username/{username}")
    UserDTO getUserByUsername(@PathVariable("username") String username) {
        return userService.getUserByUsername(username);
    }

    @GetMapping("/")
    Greeting greeting() {
        List<UserDTO> users = userService.getUsers();
        if (!users.isEmpty()) {
            UserDTO user = users.getFirst();
            return new Greeting(user.id(), "Hello, " + user.name());
        } else {
            return new Greeting(-1, "Hello, World!hvjhgugigugufufy");
        }
    }

    private final UserService userService;
}
