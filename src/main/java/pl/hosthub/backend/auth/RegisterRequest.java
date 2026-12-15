package pl.hosthub.backend.auth;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank
        @Size(max = 255)
        String username,

        @NotBlank
        @Size(min = 3, max = 72)
        String password,

        @NotBlank
        String confirmPassword,

        @NotBlank
        @Size(max = 255)
        String name,

        @NotBlank
        @Size(max = 255)
        String lastname,

        @NotBlank
        @Email
        @Size(max = 255)
        String email
) {
    @AssertTrue(message = "Passwords do not match")
    public boolean isPasswordMatching() {
        return password != null &&
                password.equals(confirmPassword);
    }
}
