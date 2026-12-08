package pl.hosthub.backend;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

import pl.hosthub.backend.db.UserRepository;
import pl.hosthub.backend.db.User;

@RestController
@RequestMapping("/api")
public class Controller {
    private final UserRepository userRepository;

    public Controller(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/")
    public Greeting greeting() {
        List<User> users = userRepository.findAll();
        if (!users.isEmpty()) {
            User user = users.getFirst();
            return new Greeting(user.getId(), "Hello, " + user.getName());
        } else {
            return new Greeting(-1, "Hello, World!");
        }
    }
}
