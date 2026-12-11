package com.shukla.payload.response;

import com.shukla.enums.FlightStatus;
import lombok.*;

import java.time.Instant;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FlightResponse {

    private Long id;
    private String flightNumber;
    private AirlineResponse airlineResponse;
    private AircraftResponse aircraftResponse;
    private AirportResponse airportResponse;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private FlightStatus status;
    private Double lowestPrice;
    private Integer totatlAvailableSeats;
    private Instant createdAt;
    private Instant updatedAt;
}
