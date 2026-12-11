package com.shukla.mapper;

import com.shukla.model.Airport;
import com.shukla.payload.request.AirportRequest;
import com.shukla.payload.response.AirportResponse;

public class AirportMapper {

    public static Airport toEntity(AirportRequest request){
        if(request==null){return null;}

        return Airport.builder()
                .iataCode(request.getIataCode())
                .name(request.getName())
                .timeZone(request.getTimeZone())
                .address(request.getAddress())
                .geoCode(request.getGeoCode())
                .build();

    }

    public static AirportResponse toResponse(Airport airport){
        if(airport==null){
            return null;
        }

        return AirportResponse.builder()
                .id(airport.getId())
                .iataCode(airport.getIataCode())
                .name(airport.getName())
                .detailedName(airport.getDetailedName())
                .timeZone(airport.getTimeZone())
                .address(airport.getAddress())
                .cityResponse(CityMapper.toResponse(airport.getCity()))
                .geoCode(airport.getGeoCode())
                .build();

    }

    public static void updateEntity(AirportRequest airportRequest,
                                               Airport existingAirport){
        if(airportRequest==null || existingAirport==null){
            return;
        }
        if(airportRequest.getName()!=null){
            existingAirport.setName(airportRequest.getName());
        }
        if(airportRequest.getAddress()!=null){
            existingAirport.setAddress(airportRequest.getAddress());
        }
        if(airportRequest.getGeoCode()!=null){
            existingAirport.setGeoCode(airportRequest.getGeoCode());
        }
    }

}
