package pl.hosthub.backend.user;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;
import pl.hosthub.backend.exception.ReservationNotFoundException;
import pl.hosthub.backend.exception.UserNotFoundException;
import pl.hosthub.backend.reservation.ReservationRepository;
import pl.hosthub.backend.reservation.ReservationDto;
import pl.hosthub.backend.reservation.ReservationMapper;
import pl.hosthub.backend.reservation.UserReservationDto;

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

    @Transactional(readOnly = true)
    List<ReservationDto> getUserReservations(Long id) {
        User user = getUserEntity(id);
        return user.getReservations().stream().map(reservationMapper::toDto).toList();
    }

    @Transactional
    UserDto createUser(@RequestBody UserRequest request) {
        var user = userMapper.toEntity(request);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userMapper.toDto(userRepository.save(user));
    }

    @Transactional
    UserDto updateUser(Long id, @RequestBody UserRequest request) {
        var user = getUserEntity(id);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userMapper.updateEntity(request, user);
        return userMapper.toDto(user);
    }

    @Transactional
    void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    List<UserReservationDto> getMyReservations(Long id) {
        return getUserEntity(id).getReservations().stream().map(reservationMapper::toUserDto).toList();
    }

    @Transactional(readOnly = true)
    UserReservationDto getMyReservationById(Long id, Long reservationId) {
        return reservationMapper.toUserDto(reservationRepository.findById(reservationId)
                .orElseThrow(() -> new ReservationNotFoundException(reservationId)));
    }

    private User getUserEntity(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
    }

    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final ReservationRepository reservationRepository;
    private final UserMapper userMapper;
    private final ReservationMapper reservationMapper;
}
