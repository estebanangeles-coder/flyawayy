package com.example.flyawayy.service;

import com.example.flyawayy.domain.Booking;
import com.example.flyawayy.dto.ResponseBookingDTO;
import com.example.flyawayy.repository.BookingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;

    public ResponseBookingDTO findById(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found: " + id));
        ResponseBookingDTO dto = new ResponseBookingDTO();
        dto.setId(booking.getId());
        dto.setBookingDate(booking.getBookingDate());
        dto.setFlightId(booking.getFlight().getId());
        dto.setFlightNumber(booking.getFlight().getFlightNumber());
        dto.setCustomerId(booking.getCustomer().getId());
        dto.setCustomerFirstName(booking.getCustomer().getFirstName());
        dto.setCustomerLastName(booking.getCustomer().getLastName());
        dto.setEstDepartureTime(booking.getFlight().getEstDepartureTime());
        dto.setEstArrivalTime(booking.getFlight().getEstArrivalTime());
        return dto;
    }

    public void deleteAll() {
        bookingRepository.deleteAll();
    }
}
