package com.example.flyawayy.dto;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public class ResponseBookingDTO {
    private Long id;
    private LocalDateTime bookingDate;
    private Long flightId;
    private String flightNumber;
    private Long customerId;
    private String customerFirstName;
    private String customerLastName;
    private LocalDateTime estDepartureTime;
    private LocalDateTime estArrivalTime;
}