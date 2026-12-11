package com.shukla.mapper;

import com.shukla.model.Flight;
import com.shukla.payload.request.FlightRequest;
import com.shukla.payload.response.AircraftResponse;
import com.shukla.payload.response.AirlineResponse;
import com.shukla.payload.response.AirportResponse;
import com.shukla.payload.response.FlightResponse;

public class FlightMapper {

    public static Flight toEntity(FlightRequest request){
        if(request==null)return null;

        return Flight.builder()
                .flightNumber(request.getFlightNumber())
                .aircraftId(request.getAircraftId())
                .departureAirportId(request.getDepartureAirportId())
                .arrivalAirportId(request.getArrivalAirportId())
                .build();
    }

    public static FlightResponse toResponse(Flight flight,
                                            AircraftResponse aircraftResponse,
                                            AirlineResponse airlineResponse,
                                            AirportResponse departureAirport,
                                            AirportResponse arrivalAirport){
        if(flight==null)return null;

        return FlightResponse.builder()
                .id(flight.getId())
                .flightNumber(flight.getFlightNumber())
                .airlineResponse(AirlineResponse.builder()
                        .id(flight.getId())
                        .build())
                .build();
    }

}
