package com.example.flyawayy.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public class RequestFlightDTO {

    @NotBlank(message = "Airline name is required")
    private String airlineName;

    @NotBlank(message = "Flight number is required")
    @Pattern(regexp = "^[A-Z]{2,3}[0-9]{3}$", message = "Flight number must match format: 2-3 uppercase letters followed by 3 digits")
    private String flightNumber;

    @NotNull(message = "Departure time is required")
    private LocalDateTime estDepartureTime;

    @NotNull(message = "Arrival time is required")
    private LocalDateTime estArrivalTime;

    @NotNull(message = "Available seats is required")
    @Min(value = 1, message = "Available seats must be greater than 0")
    private Integer availableSeats;
}