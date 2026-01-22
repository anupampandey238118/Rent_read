package com.crio.rent_read.controller;

import com.crio.rent_read.dto.response.RentalResponse;
import com.crio.rent_read.service.RentalService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/rentals")
@RequiredArgsConstructor
public class RentalController {

    private final RentalService rentalService;

    @PostMapping("/users/{userId}/books/{bookId}")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public ResponseEntity<RentalResponse> rentBook(@PathVariable Long userId, @PathVariable Long bookId) {
        return ResponseEntity.status(HttpStatus.CREATED).body(rentalService.rentBook(userId, bookId));
    }

    @GetMapping("/active-rentals/users/{userId}")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public List<RentalResponse> getActiveRentals(@PathVariable Long userId) {
        return rentalService.getActiveRentals(userId);
    }

    @PutMapping("/{rentalId}")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void returnBook(@PathVariable Long rentalId) {
        rentalService.returnBook(rentalId);
    }
}