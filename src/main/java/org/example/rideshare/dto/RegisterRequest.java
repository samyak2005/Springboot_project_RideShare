package org.example.rideshare.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {

    @NotBlank(message = "username required")
    @Size(min = 3, max = 20)
    private String username;

    @NotBlank(message = "password required")
    @Size(min = 4)
    private String password;

    @NotBlank(message = "role required")
    @Pattern(regexp = "ROLE_USER|ROLE_DRIVER")
    private String role;

}
