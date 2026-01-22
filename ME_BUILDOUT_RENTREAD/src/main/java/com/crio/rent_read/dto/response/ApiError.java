package com.crio.rent_read.dto.response;

import lombok.*;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiError {
    private String message;
    private String httpStatus;
    private LocalDateTime localDateTime;
}
