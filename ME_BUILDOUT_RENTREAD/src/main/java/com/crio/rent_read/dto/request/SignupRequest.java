package com.crio.rent_read.dto.request;
import lombok.*;
import jakarta.validation.constraints.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SignupRequest {
    @Email @NotBlank
    private String email;
    @NotBlank 
    private String password;
    @NotBlank
    private String firstName;
    @NotBlank
    private String lastName;
    private String role; // optional: ADMIN or USER
}