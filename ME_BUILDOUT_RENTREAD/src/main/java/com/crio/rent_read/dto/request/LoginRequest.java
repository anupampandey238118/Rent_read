package com.crio.rent_read.dto.request;

import lombok.*;
import jakarta.validation.constraints.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequest {
    @Email @NotBlank
    private String email;
    @NotBlank
    private String password;
}
