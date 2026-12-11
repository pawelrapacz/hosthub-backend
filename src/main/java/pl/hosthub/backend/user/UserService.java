package pl.hosthub.backend.user;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.hosthub.backend.exception.UserNotFoundException;
import pl.hosthub.backend.reservation.ReservationDto;
import pl.hosthub.backend.reservation.ReservationMapper;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    UserDto getUserById(Long id) {
        return userMapper.toDto(getUserEntity(id));
    }

    UserDto getUserByUsername(String username) {
        return userMapper.toDto(
                userRepository.findByUsername(username).orElseThrow(() -> new UserNotFoundException(username)));
    }

    List<UserDto> getUsers() {
        return userRepository.findAll().stream().map(userMapper::toDto).toList();
    }

    List<ReservationDto> getUserReservations(Long id) {
        User user = getUserEntity(id);
        return user.getReservations().stream().map(reservationMapper::toDto).toList();
    }

    private User getUserEntity(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
    }

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final ReservationMapper reservationMapper;
}
