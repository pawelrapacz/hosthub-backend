package pl.hosthub.backend.auth.security;

import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NullMarked;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import pl.hosthub.backend.user.UserRepository;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    @Override
    @NullMarked
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        var user =
                userRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("User not " +
                        "found of username: " + username));
        return new UserPrincipal(user.getId(), user.getUsername(), user.getPassword());
    }

    private final UserRepository userRepository;
}
