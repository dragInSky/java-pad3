package ru.driagin.studentsecurity.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.nio.charset.StandardCharsets;

@Getter
@Setter
public class RegistrationForm {

    @NotBlank
    @Size(max = 60)
    private String firstName;

    @NotBlank
    @Email
    @Size(max = 254)
    private String email;

    @NotBlank
    @Size(max = 60)
    private String lastName;

    @NotBlank
    @Size(min = 8, max = 72)
    private String password;

    public boolean passwordFitsBcrypt() {
        return password != null && password.getBytes(StandardCharsets.UTF_8).length <= 72;
    }
}
