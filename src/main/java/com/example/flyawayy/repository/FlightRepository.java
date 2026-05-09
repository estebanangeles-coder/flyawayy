package com.example.flyawayy.repository;

import com.example.flyawayy.domain.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface FlightRepository extends JpaRepository<Flight, Long> {
    Optional<Flight> findByFlightNumber(String flightNumber);
    List<Flight> findByFlightNumberContainingIgnoreCaseAndAirlineNameContainingIgnoreCase(
            String flightNumber, String airlineName);
}
