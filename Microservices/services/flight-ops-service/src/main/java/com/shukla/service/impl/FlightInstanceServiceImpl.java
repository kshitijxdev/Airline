package com.shukla.service.impl;

import com.shukla.mapper.FlightInstanceMapper;
import com.shukla.model.Flight;
import com.shukla.model.FlightInstance;
import com.shukla.payload.request.FlightInstanceRequest;
import com.shukla.payload.response.*;
import com.shukla.repository.FlightInstanceRepository;
import com.shukla.repository.FlightRepository;
import com.shukla.service.FlightInstanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class FlightInstanceServiceImpl implements FlightInstanceService {

    private final FlightInstanceRepository flightInstanceRepository;
    private final FlightRepository flightRepository;

    @Override
    public FlightInstanceResponse createFlightInstance
            (Long airlineId, FlightInstanceRequest request) {

        Flight flight = flightRepository.findById(request.getFlightId())
                .orElseThrow(()->
                        new RuntimeException("Flight Not Found"));

        AircraftResponse aircraftResponse = AircraftResponse.builder()
                .id(1L)
                .totalSeats(90)
                .build();

        FlightInstance flightInstance = FlightInstanceMapper
                .toEntity(request,flight);
        flightInstance.setTotalSeats(aircraftResponse.getTotalSeats());
        flightInstance.setAvailableSeats(aircraftResponse.getTotalSeats());

        FlightInstance saved = flightInstanceRepository
                .save(flightInstance);

        return convertToFlightInstanceResponse(saved);
    }

    @Override
    public FlightInstanceResponse getFlightInstanceById(Long id) {
        FlightInstance flightInstance = flightInstanceRepository
                .findById(id).orElseThrow(()-> new RuntimeException
                        ("Flight instance not found with id: "+id));
        return convertToFlightInstanceResponse(flightInstance);

    }

    @Override
    public Page<FlightInstanceResponse> getByAirlineId
            (Long airlineId, Long departureAirportid,
             Long arrivalAirportId, Long flightId,
             LocalDate onDate, Pageable pageable) {

        LocalDateTime start = onDate!=null? onDate.atStartOfDay():null;
        LocalDateTime end = onDate!=null? onDate.plusDays(1)
                .atStartOfDay():null;

        return flightInstanceRepository.findByAirlineId(
                airlineId, departureAirportid, arrivalAirportId,
                flightId, start, end, pageable)
                .map(this::convertToFlightInstanceResponse);
    }

    @Override
    public FlightInstanceResponse updateFlightInstance
            (Long id, FlightInstanceRequest request) {
        FlightInstance existing = flightInstanceRepository
                .findById(id).orElseThrow(()-> new
                        RuntimeException("Flight instance not found"));

        FlightInstanceMapper.updateEntity(request, existing);

        FlightInstance updated = flightInstanceRepository.save(existing);
        return convertToFlightInstanceResponse(updated);
    }

    @Override
    public ApiResponse deleteFlightInstance(Long id) {
        FlightInstance flightInstance = flightInstanceRepository
                .findById(id).orElseThrow(()-> new
                        RuntimeException("Flight Instance not found"));
        flightInstanceRepository.delete(flightInstance);
        return new ApiResponse("Deleted flight instance successfully");
    }

    private FlightInstanceResponse convertToFlightInstanceResponse
            (FlightInstance flightInstance){
        AirlineResponse airline = AirlineResponse.builder()
                .id(flightInstance.getAirlineId())
                .build();
        AirportResponse departureAirport = AirportResponse.builder()
                .id(flightInstance.getDepartureAirportId())
                .build();
        AirportResponse arrivalAirport = AirportResponse.builder()
                .id(flightInstance.getArrivalAirportId())
                .build();
        AircraftResponse aircraftResponse = AircraftResponse.builder()
                .id(flightInstance.getFlight().getAircraftId())
                .build();

        return FlightInstanceMapper.toResponse
                (flightInstance, aircraftResponse, airline,
                        departureAirport, arrivalAirport);
    }
}
