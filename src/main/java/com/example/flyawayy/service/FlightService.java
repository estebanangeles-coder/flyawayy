package com.example.flyawayy.service;

import com.example.flyawayy.domain.Booking;
import com.example.flyawayy.domain.Flight;
import com.example.flyawayy.domain.User;
import com.example.flyawayy.dto.RequestFlightDTO;
import com.example.flyawayy.dto.ResponseFlightDTO;
import com.example.flyawayy.repository.BookingRepository;
import com.example.flyawayy.repository.FlightRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FlightService {

    private final FlightRepository flightRepository;
    private final BookingRepository bookingRepository;
    private final ModelMapper modelMapper;

    public ResponseFlightDTO create(RequestFlightDTO dto) {
        if (!dto.getEstDepartureTime().isBefore(dto.getEstArrivalTime())) {
            throw new RuntimeException("Departure time must be before arrival time");
        }
        if (flightRepository.findByFlightNumber(dto.getFlightNumber()).isPresent()) {
            throw new RuntimeException("Flight number already exists: " + dto.getFlightNumber());
        }
        Flight flight = modelMapper.map(dto, Flight.class);
        Flight saved = flightRepository.save(flight);
        return modelMapper.map(saved, ResponseFlightDTO.class);
    }

    public List<ResponseFlightDTO> search(String flightNumber, String airlineName) {
        String fn = flightNumber != null ? flightNumber : "";
        String an = airlineName != null ? airlineName : "";
        return flightRepository
                .findByFlightNumberContainingIgnoreCaseAndAirlineNameContainingIgnoreCase(fn, an)
                .stream()
                .map(f -> modelMapper.map(f, ResponseFlightDTO.class))
                .toList();
    }

    public Long book(Long flightId, User user) {
        Flight flight = flightRepository.findById(flightId)
                .orElseThrow(() -> new RuntimeException("Flight not found: " + flightId));
        if (flight.getAvailableSeats() <= 0) {
            throw new RuntimeException("No available seats");
        }
        flight.setAvailableSeats(flight.getAvailableSeats() - 1);
        flightRepository.save(flight);

        Booking booking = new Booking();
        booking.setFlight(flight);
        booking.setCustomer(user);
        booking.setBookingDate(LocalDateTime.now());
        return bookingRepository.save(booking).getId();
    }

    public ResponseFlightDTO findById(Long id) {
        Flight flight = flightRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Flight not found: " + id));
        return modelMapper.map(flight, ResponseFlightDTO.class);
    }

    public void deleteAll() {
        bookingRepository.deleteAll();
        flightRepository.deleteAll();
    }
}