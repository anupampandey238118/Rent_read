package com.crio.rent_read.dto.response;

import com.crio.rent_read.entity.Book;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookResponse {
    private Long id;
    private String title;
    private String author;
    private String genre;
    private String availabilityStatus;

    public static BookResponse fromEntity(Book b) {
        return new BookResponse(b.getId(), b.getTitle(), b.getAuthor(), b.getGenre(), b.getAvailabilityStatus().name());
    }
}
