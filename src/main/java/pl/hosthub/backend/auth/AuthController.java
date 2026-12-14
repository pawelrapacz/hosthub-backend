package pl.hosthub.backend.auth;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import pl.hosthub.backend.auth.security.UserPrincipal;
import pl.hosthub.backend.exception.UserNotFoundException;
import pl.hosthub.backend.user.UserDto;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    @PostMapping("/login")
    ResponseEntity<Void> login(@Valid @RequestBody LoginRequest loginRequest,
                               HttpServletRequest request,
                               HttpServletResponse response) {

        authService.login(loginRequest, request, response);
        return ResponseEntity.ok().build();
    }

    private final AuthService authService;
}
