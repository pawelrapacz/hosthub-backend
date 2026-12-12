package pl.hosthub.backend.user;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import pl.hosthub.backend.exception.UserNotFoundException;
import pl.hosthub.backend.reservation.ReservationDto;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
class UserController {

    @GetMapping
    List<UserDto> getUsers() {
        return userService.getUsers();
    }

    @GetMapping("/{id}")
    UserDto getUserById(@PathVariable("id") Long id) {
        return userService.getUserById(id);
    }

    @GetMapping("/username/{username}")
    UserDto getUserByUsername(@PathVariable("username") String username) {
        return userService.getUserByUsername(username);
    }

    @Transactional
    @GetMapping("/{id}/reservations")
    List<ReservationDto> getUserReservations(@PathVariable("id") Long id) {
        return userService.getUserReservations(id);
    }

    private final UserService userService;
}
