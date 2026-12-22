package com.shukla.service.impl;

import com.shukla.enums.FlightStatus;
import com.shukla.mapper.FlightMapper;
import com.shukla.model.Flight;
import com.shukla.payload.request.FlightRequest;
import com.shukla.payload.response.AircraftResponse;
import com.shukla.payload.response.AirlineResponse;
import com.shukla.payload.response.AirportResponse;
import com.shukla.payload.response.FlightResponse;
import com.shukla.repository.FlightRepository;
import com.shukla.service.FlightService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;

@Service
@RequiredArgsConstructor
public class FlightServiceImpl implements FlightService {

    private final FlightRepository flightRepository;

    @Override
    public FlightResponse createFlight(Long airlineId,
                                       FlightRequest flightRequest) {
        if(flightRepository.existsByFlightNumber
                (flightRequest.getFlightNumber())){
            throw new RuntimeException
                    ("Flight with this number already exist");
        }
        Flight flight = FlightMapper.toEntity(flightRequest);
        flight.setAirlineId(airlineId);
        Flight saved = flightRepository.save(flight);

        return convertToFlightResponse(flight);

    }

    @Override
    public Page<FlightResponse> getFlightsByAirline
            (Long airlineId, Long departureAirportId,
             Long arrivalAirportId, Pageable pageable) {
        return flightRepository
                .findByAirlineIdAndDepartureAirportIdAndArrivalAirportId
                        (airlineId, departureAirportId,
                                arrivalAirportId, pageable)
                .map(this::convertToFlightResponse);
    }

    @Override
    public FlightResponse getFlightById(Long id) {
        Flight flight = flightRepository.findById(id).orElseThrow(()->
                new RuntimeException("Flight not found with this id"));

        return convertToFlightResponse(flight);
    }

    @Override
    public FlightResponse updateFlight(Long id, FlightRequest request) {
        Flight existing = flightRepository.findById(id).orElseThrow(()->
                new RuntimeException("Flight not found with this id"));

        if(request.getFlightNumber()!=null &&
                flightRepository.existsByFlightNumberAndIdNot
                        (request.getFlightNumber(),id)){
            throw new RuntimeException("Flight already exist");
        }
        FlightMapper.updateEntity(request, existing);
        Flight updated = flightRepository.save(existing);
        return convertToFlightResponse(updated);
    }

    @Override
    public FlightResponse changeStatus(Long id, FlightStatus status) {
        Flight flight = flightRepository.findById(id).orElseThrow(()->
                new RuntimeException("Flight not found with this id"));
        flight.setStatus(status);
        Flight updated = flightRepository.save(flight);
        return convertToFlightResponse(updated);
    }

    @Override
    public void deleteFlight(Long airlineId, Long id) {
        Flight flight = flightRepository.findByAirlineIdandId
                (airlineId,id).orElseThrow(()->
                new RuntimeException("Flight not found with this id"));



    }

    public FlightResponse convertToFlightResponse(Flight flight){
        AircraftResponse aircraft = AircraftResponse.builder()
                .id(flight.getId())
                .build();

        AirlineResponse airline = AirlineResponse.builder()
                .id(flight.getAirlineId())
                .build();
        AirportResponse departureAirport = AirportResponse.builder()
                .id(flight.getDepartureAirportId())
                .build();

        AirportResponse arrivalAirport = AirportResponse.builder()
                .id(flight.getArrivalAirportId())
                .build();

        return FlightMapper.toResponse
                (flight, aircraft, airline, departureAirport,
                        arrivalAirport);

    }}
