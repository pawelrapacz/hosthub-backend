package pl.hosthub.backend.user;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.web.util.UriBuilder;
import pl.hosthub.backend.auth.security.UserPrincipal;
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

    @PostMapping
    ResponseEntity<UserDto> createUser(@RequestBody UserRequest request) {
        var created = userService.createUser(request);
        URI createdUri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(createdUri).body(created);
    }

    @PutMapping("/{id}")
    UserDto updateUser(@PathVariable Long id, @RequestBody UserRequest request) {
        return userService.updateUser(id, request);
    }

    @DeleteMapping("/{id}")
    void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }

    @GetMapping("/me")
    UserDto getMe(@AuthenticationPrincipal UserPrincipal user) {
        return userService.getUserById(user.getId());
    }

    private final UserService userService;
}
