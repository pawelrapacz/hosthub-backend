package pl.hosthub.backend.auth;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

public record LoginRequest(@NotBlank String username, @NotEmpty String password) {
}
