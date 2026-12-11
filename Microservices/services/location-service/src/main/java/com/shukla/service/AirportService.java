package com.shukla.service;

import com.shukla.payload.request.AirportRequest;
import com.shukla.payload.response.AirportResponse;

import java.util.List;

public interface AirportService {

    AirportResponse createAirport(AirportRequest request);
    AirportResponse getAirportById(Long id) throws Exception;
    List<AirportResponse> getAllAirports();
    AirportResponse updateAirport(Long id, AirportRequest request) throws Exception;
    void deleteAirport(Long id);
    List<AirportResponse> getAirportByCity(Long cityId);

}
