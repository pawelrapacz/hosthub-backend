package pl.hosthub.backend.auth;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.context.SecurityContextHolderStrategy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.hosthub.backend.exception.UserRegistrationConflict;
import pl.hosthub.backend.user.*;

@Service
@RequiredArgsConstructor
public class AuthService {
    void login(LoginRequest loginRequest, HttpServletRequest request, HttpServletResponse response) {
        Authentication authenticationRequest =
                UsernamePasswordAuthenticationToken.unauthenticated(loginRequest.username(), loginRequest.password());

        Authentication authenticationResponse =
                authenticationManager.authenticate(authenticationRequest);

        SecurityContext securityContext = contextHolderStrategy.getContext();
        securityContext.setAuthentication(authenticationResponse);
        contextHolderStrategy.setContext(securityContext);

        contextRepository.saveContext(securityContext, request, response);
    }

    @Transactional
    void register(RegisterRequest registerRequest, HttpServletRequest request, HttpServletResponse response) {
        if (userRepository.existsByUsername(registerRequest.username()))
            throw new UserRegistrationConflict("Account with this username already exists.");

        if (userRepository.existsByEmail(registerRequest.email()))
            throw new RuntimeException("Account with this email already exists.");

        var user = new User();
        user.setUsername(registerRequest.username());
        user.setPassword(passwordEncoder.encode(registerRequest.password()));
        user.setName(registerRequest.name());
        user.setLastname(registerRequest.lastname());
        user.setEmail(registerRequest.email());
        user.setRole(UserRole.USER);

        userRepository.save(user);

//        var loginReq = new LoginRequest(registerRequest.username(), registerRequest.password());
//        login(loginReq, request, response);
    }

    private final SecurityContextHolderStrategy contextHolderStrategy =
            SecurityContextHolder.getContextHolderStrategy();

    private final SecurityContextRepository contextRepository =
            new HttpSessionSecurityContextRepository();

    private final AuthenticationManager authenticationManager;

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;
}
