package pl.hosthub.backend.user;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.hosthub.backend.exception.UserNotFoundException;
import pl.hosthub.backend.reservation.ReservationDto;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    UserDto getUserById(Long id) {
        return new UserDto(getUserEntity(id));
    }

    UserDto getUserByUsername(String username) {
        return new UserDto(
                userRepository.findByUsername(username).orElseThrow(() -> new UserNotFoundException(username)));
    }

    List<UserDto> getUsers() {
        return userRepository.findAll().stream().map(UserDto::new).toList();
    }

    List<ReservationDto> getUserReservations(Long id) {
        User user = getUserEntity(id);
        return user.getReservations().stream().map(ReservationDto::new).toList();
    }

    private User getUserEntity(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
    }

    private final UserRepository userRepository;
}
