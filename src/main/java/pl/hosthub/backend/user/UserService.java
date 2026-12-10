package pl.hosthub.backend.user;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.hosthub.backend.exception.UserNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    UserDTO getUserById(Long id) {
        return new UserDTO(
                userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(id)));
    }

    UserDTO getUserByUsername(String username) {
        return new UserDTO(
                userRepository.findByUsername(username).orElseThrow(() -> new UserNotFoundException(username)));
    }

    List<UserDTO> getUsers() {
        return userRepository.findAll().stream().map(UserDTO::new).toList();
    }

    private final UserRepository userRepository;
}
