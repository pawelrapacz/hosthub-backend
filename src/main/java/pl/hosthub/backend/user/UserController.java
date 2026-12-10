package pl.hosthub.backend.user;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import pl.hosthub.backend.reservation.ReservationDTO;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
class UserController {

    @GetMapping
    List<UserDTO> getUsers() {
        return userService.getUsers();
    }

    @GetMapping("/{id}")
    UserDTO getUserById(@PathVariable("id") Long id) {
        return userService.getUserById(id);
    }

    @GetMapping("/username/{username}")
    UserDTO getUserByUsername(@PathVariable("username") String username) {
        return userService.getUserByUsername(username);
    }

    @Transactional
    @GetMapping("/{id}/reservations")
    List<ReservationDTO> getUserReservations(@PathVariable("id") Long id) {
        return userService.getUserReservations(id);
    }

    private final UserService userService;
}
