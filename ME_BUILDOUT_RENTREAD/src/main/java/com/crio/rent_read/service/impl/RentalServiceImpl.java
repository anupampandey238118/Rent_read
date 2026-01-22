package com.crio.rent_read.service.impl;

import com.crio.rent_read.dto.response.RentalResponse;
import com.crio.rent_read.exception.BadRequestException;
import com.crio.rent_read.exception.ResourceNotFoundException;
import com.crio.rent_read.entity.*;
import com.crio.rent_read.repository.*;
import com.crio.rent_read.service.RentalService;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RentalServiceImpl implements RentalService {
    private static final Logger log = LoggerFactory.getLogger(RentalServiceImpl.class);

    private final UserRepository userRepository;
    private final BookRepository bookRepository;
    private final RentalRepository rentalRepository;

    private static final int MAX_ACTIVE_RENTALS = 2;

    @Override
    public RentalResponse rentBook(Long userId, Long bookId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Book book = bookRepository.findById(bookId).orElseThrow(() -> new ResourceNotFoundException("Book not found"));

        if (book.getAvailabilityStatus() != AvailabilityStatus.AVAILABLE) {
            throw new BadRequestException("Book is not available for rent");
        }

        List<Rental> active = rentalRepository.findByUserIdAndReturnDateIsNull(userId);
        if (active.size() >= MAX_ACTIVE_RENTALS) {
            throw new BadRequestException("User has already reached maximum book rental limit!");
        }

        Rental rental = Rental.builder()
                .user(user)
                .book(book)
                .rentedAt(LocalDate.now())
                .returnDate(null)
                .build();

        book.setAvailabilityStatus(AvailabilityStatus.NOT_AVAILABLE);
        bookRepository.save(book);
        Rental saved = rentalRepository.save(rental);

        log.info("User {} rented book {} (rental id={})", user.getEmail(), book.getTitle(), saved.getId());
        return RentalResponse.fromEntity(saved);
    }

    @Override
    public List<RentalResponse> getActiveRentals(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("User not found");
        }
        return rentalRepository.findByUserIdAndReturnDateIsNull(userId).stream().map(RentalResponse::fromEntity).collect(Collectors.toList());
    }

    @Override
    public void returnBook(Long rentalId) {
        Rental rental = rentalRepository.findById(rentalId).orElseThrow(() -> new ResourceNotFoundException("Rental not found"));
        if (rental.getReturnDate() != null) {
            throw new BadRequestException("Book already returned");
        }
        rental.setReturnDate(LocalDate.now());
        Book book = rental.getBook();
        book.setAvailabilityStatus(AvailabilityStatus.AVAILABLE);
        bookRepository.save(book);
        rentalRepository.save(rental);
        log.info("Rental {} returned for book {}", rental.getId(), book.getTitle());
    }
}
