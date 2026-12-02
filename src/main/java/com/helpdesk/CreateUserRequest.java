package com.helpdesk;
import jakarta.validation.constraints.*;

public record CreateUserRequest(
        @NotBlank String name,
        @NotBlank @Email String email,
        @NotNull Role role
) {}
/*
* Email validates the format of the email
* */


