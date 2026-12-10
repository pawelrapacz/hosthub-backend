package pl.hosthub.backend.user;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.hosthub.backend.exception.UserNotFoundException;
import pl.hosthub.backend.reservation.ReservationDTO;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    UserDTO getUserById(Long id) {
        return new UserDTO(getUserEntity(id));
    }

    UserDTO getUserByUsername(String username) {
        return new UserDTO(
                userRepository.findByUsername(username).orElseThrow(() -> new UserNotFoundException(username)));
    }

    List<UserDTO> getUsers() {
        return userRepository.findAll().stream().map(UserDTO::new).toList();
    }

    List<ReservationDTO> getUserReservations(Long id) {
        User user = getUserEntity(id);
        return user.getReservations().stream().map(ReservationDTO::new).toList();
    }

    private User getUserEntity(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
    }

    private final UserRepository userRepository;
}
