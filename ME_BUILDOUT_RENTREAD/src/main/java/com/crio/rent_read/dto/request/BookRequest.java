package com.crio.rent_read.dto.request;


import lombok.*;
import jakarta.validation.constraints.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookRequest {
    @NotBlank private String title;
    @NotBlank private String author;
    private String genre;
    private String availabilityStatus; // OPTIONAL: AVAILABLE / NOT_AVAILABLE
}
