package pl.hosthub.backend.auth;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    @PostMapping("/register")
    ResponseEntity<Void> register(@Valid @RequestBody RegisterRequest registerRequest,
                                  HttpServletRequest request,
                                  HttpServletResponse response) {
        authService.register(registerRequest, request, response);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    private final AuthService authService;
}
