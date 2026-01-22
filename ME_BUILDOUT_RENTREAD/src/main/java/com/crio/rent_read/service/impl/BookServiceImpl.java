package com.crio.rent_read.service.impl;

import com.crio.rent_read.dto.request.BookRequest;
import com.crio.rent_read.dto.response.BookResponse;
import com.crio.rent_read.exception.ResourceNotFoundException;
import com.crio.rent_read.entity.Book;
import com.crio.rent_read.entity.AvailabilityStatus;
import com.crio.rent_read.repository.BookRepository;
import com.crio.rent_read.service.BookService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {
    private static final Logger log = LoggerFactory.getLogger(BookServiceImpl.class);
    private final BookRepository bookRepository;

    @Override
    public BookResponse createBook(BookRequest request) {
        Book book = Book.builder()
                .title(request.getTitle())
                .author(request.getAuthor())
                .genre(request.getGenre())
                .availabilityStatus(request.getAvailabilityStatus() == null ?
                        AvailabilityStatus.AVAILABLE :
                        AvailabilityStatus.valueOf(request.getAvailabilityStatus()))
                .build();

        Book saved = bookRepository.save(book);
        log.info("Book created: {} (id={})", saved.getTitle(), saved.getId());
        return BookResponse.fromEntity(saved);
    }

    @Override
    public BookResponse updateBook(Long id, BookRequest request) {
        Book book = bookRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Book not found"));
        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setGenre(request.getGenre());
        if (request.getAvailabilityStatus() != null) {
            book.setAvailabilityStatus(AvailabilityStatus.valueOf(request.getAvailabilityStatus()));
        }
        Book saved = bookRepository.save(book);
        log.info("Book updated: {} (id={})", saved.getTitle(), saved.getId());
        return BookResponse.fromEntity(saved);
    }

    @Override
    public void deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new ResourceNotFoundException("Book not found");
        }
        bookRepository.deleteById(id);
        log.info("Book deleted: id={}", id);
    }

    @Override
    public List<BookResponse> getAllBooks() {
        return bookRepository.findAll().stream().map(BookResponse::fromEntity).collect(Collectors.toList());
    }
}