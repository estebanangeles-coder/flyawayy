package com.example.flyawayy.controller;

import com.example.flyawayy.domain.User;
import com.example.flyawayy.dto.RequestFlightDTO;
import com.example.flyawayy.dto.ResponseFlightDTO;
import com.example.flyawayy.service.FlightService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/flights")
@RequiredArgsConstructor
public class FlightController {

    private final FlightService flightService;

    @PostMapping("/create")
    public ResponseEntity<ResponseFlightDTO> create(@Valid @RequestBody RequestFlightDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(flightService.create(dto));
    }

    @GetMapping("/search")
    public ResponseEntity<List<ResponseFlightDTO>> search(
            @RequestParam(required = false) String flightNumber,
            @RequestParam(required = false) String airlineName) {
        return ResponseEntity.ok(flightService.search(flightNumber, airlineName));
    }

    @PostMapping("/book")
    public ResponseEntity<Map<String, Long>> book(
            @RequestBody Map<String, Long> body,
            @AuthenticationPrincipal User user) {
        Long bookingId = flightService.book(body.get("flightId"), user);
        return ResponseEntity.ok(Map.of("id", bookingId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseFlightDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(flightService.findById(id));
    }

    @PostMapping("/create-many")
    public ResponseEntity<List<ResponseFlightDTO>> createMany(@RequestBody Map<String, List<RequestFlightDTO>> body) {
        List<RequestFlightDTO> inputs = body.get("inputs");
        List<ResponseFlightDTO> results = inputs.stream()
                .map(flightService::create)
                .toList();
        return ResponseEntity.status(HttpStatus.CREATED).body(results);
    }
}