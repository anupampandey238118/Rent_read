package com.crio.rent_read.dto.response;

import com.crio.rent_read.entity.Rental;
import lombok.*;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RentalResponse {
    private Long id;
    private BookResponse book;
    private LocalDate rentedAt;
    private LocalDate returnDate;

    public static RentalResponse fromEntity(Rental r) {
        BookResponse br = BookResponse.fromEntity(r.getBook());
        return new RentalResponse(r.getId(), br, r.getRentedAt(), r.getReturnDate());
    }
}