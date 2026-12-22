package com.shukla.service;

import com.shukla.payload.request.FlightInstanceRequest;
import com.shukla.payload.response.ApiResponse;
import com.shukla.payload.response.FlightInstanceResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.time.LocalDate;

public interface FlightInstanceService {

    FlightInstanceResponse createFlightInstance(
            Long userId, FlightInstanceRequest request);

    FlightInstanceResponse getFlightInstanceById(Long id);

    Page<FlightInstanceResponse> getByAirlineId(Long airlineId,
                                               Long departureAirportid,
                                               Long arrivalAirportId,
                                               Long flightId,
                                               LocalDate onDate,
                                               Pageable pageable);

    FlightInstanceResponse updateFlightInstance
            (Long id, FlightInstanceRequest request);

    ApiResponse deleteFlightInstance(Long id);
}
