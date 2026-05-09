package com.example.flyawayy.controller;

import com.example.flyawayy.service.BookingService;
import com.example.flyawayy.service.FlightService;
import com.example.flyawayy.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class CleanupController {

    private final BookingService bookingService;
    private final FlightService flightService;
    private final UserService userService;

    @DeleteMapping("/cleanup")
    public ResponseEntity<Void> cleanup() {
        bookingService.deleteAll();
        flightService.deleteAll();
        userService.deleteAll();
        return ResponseEntity.ok().build();
    }
}