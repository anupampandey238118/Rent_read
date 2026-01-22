package com.crio.rent_read.repository;

import com.crio.rent_read.entity.Rental;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface RentalRepository extends JpaRepository<Rental, Long> {
    List<Rental> findByUserIdAndReturnDateIsNull(Long userId);
    Optional<Rental> findByIdAndUserId(Long id, Long userId);
}
