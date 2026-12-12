package pl.hosthub.backend.auth;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.context.SecurityContextHolderStrategy;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.stereotype.Service;
import pl.hosthub.backend.auth.security.UserPrincipal;
import pl.hosthub.backend.user.UserDto;
import pl.hosthub.backend.user.UserService;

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

    private final SecurityContextHolderStrategy contextHolderStrategy =
            SecurityContextHolder.getContextHolderStrategy();

    private final SecurityContextRepository contextRepository =
            new HttpSessionSecurityContextRepository();

    private final AuthenticationManager authenticationManager;
}
