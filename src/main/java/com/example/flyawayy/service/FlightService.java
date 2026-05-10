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

        if (flight.getEstArrivalTime().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Cannot book a past flight");
        }
        if (flight.getEstDepartureTime().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Flight is already in transit");
        }

        List<Booking> userBookings = bookingRepository.findByCustomer(user);
        for (Booking existing : userBookings) {
            Flight existingFlight = existing.getFlight();
            boolean overlaps = flight.getEstDepartureTime().isBefore(existingFlight.getEstArrivalTime())
                    && flight.getEstArrivalTime().isAfter(existingFlight.getEstDepartureTime());
            if (overlaps) {
                throw new RuntimeException("Flight overlaps with an existing booking");
            }
        }

        flight.setAvailableSeats(flight.getAvailableSeats() - 1);
        flightRepository.save(flight);

        Booking booking = new Booking();
        booking.setFlight(flight);
        booking.setCustomer(user);
        booking.setBookingDate(LocalDateTime.now().withNano(0));
        Booking saved = bookingRepository.save(booking);

        // Guardar archivo de confirmación DESPUÉS de guardar para tener el ID
        try {
            String filename = "C:\\Users\\HP\\Documents\\GitHub\\-cs2031-2026-1-week07-tester\\flight_booking_email_" + saved.getId() + ".txt";
            java.time.format.DateTimeFormatter fmt = java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
            String content = "bookingDate: " + saved.getBookingDate().format(fmt) + "\n" +
                    "customerFirstName: " + user.getFirstName() + "\n" +
                    "customerLastName: " + user.getLastName() + "\n" +
                    "flightNumber: " + flight.getFlightNumber() + "\n" +
                    "estDepartureTime: " + flight.getEstDepartureTime().format(fmt) + "\n" +
                    "estArrivalTime: " + flight.getEstArrivalTime().format(fmt) + "\n";
            java.nio.file.Files.writeString(java.nio.file.Path.of(filename), content);
        } catch (Exception e) {
            System.err.println("ERROR ESCRIBIENDO ARCHIVO: " + e.getMessage());
        }

        return saved.getId();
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