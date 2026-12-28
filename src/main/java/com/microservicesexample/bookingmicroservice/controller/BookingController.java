package com.microservicesexample.bookingmicroservice.controller;

import com.microservicesexample.bookingmicroservice.client.StockClient;
import com.microservicesexample.bookingmicroservice.entity.BookingEntity;
import com.microservicesexample.bookingmicroservice.repository.BookingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/booking")
@RequiredArgsConstructor
public class BookingController {

    private final BookingRepository bookingRepository;
    private final StockClient stockClient;

    @GetMapping
    public List<BookingEntity> getAll() {
        return bookingRepository.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookingEntity create(@Valid @RequestBody BookingEntity booking, @AuthenticationPrincipal Jwt jwt) {
        if (!stockClient.isAvailable(booking.getCode(), booking.getQuantity(), jwt.getTokenValue())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "No hay stock suficiente");
        }
        booking.setId(null);
        return bookingRepository.save(booking);
    }
}
