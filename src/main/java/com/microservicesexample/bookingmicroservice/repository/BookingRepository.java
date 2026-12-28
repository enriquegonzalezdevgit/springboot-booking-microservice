package com.microservicesexample.bookingmicroservice.repository;

import com.microservicesexample.bookingmicroservice.entity.BookingEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<BookingEntity, Long> {
}
