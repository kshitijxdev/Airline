package com.shukla.service;

import com.shukla.enums.FlightStatus;
import com.shukla.payload.request.FlightRequest;
import com.shukla.payload.response.FlightResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface FlightService {

    FlightResponse createFlight(Long airlineId, FlightRequest flightRequest);
    Page<FlightResponse> getFlightsByAirline(Long airlineId,
                                             Long departureAirportId,
                                             Long arrivalAirportId,
                                             Pageable pageable
    );
    FlightResponse getFlightById(Long id);
    FlightResponse updateFlight(Long id, FlightRequest request);
    FlightResponse changeStatus(Long id, FlightStatus status);
    void deleteFlight(Long airlineId, Long id);


}
