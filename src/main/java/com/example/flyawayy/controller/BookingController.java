package com.example.flyawayy.controller;

import com.example.flyawayy.dto.ResponseBookingDTO;
import com.example.flyawayy.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/flights")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @GetMapping("/book/{id}")
    public ResponseEntity<ResponseBookingDTO> getBooking(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.findById(id));
    }
}
