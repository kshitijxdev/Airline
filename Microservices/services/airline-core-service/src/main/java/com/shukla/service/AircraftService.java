package com.shukla.service;

import com.shukla.payload.request.AircraftRequest;
import com.shukla.payload.response.AircraftResponse;

import java.util.List;

public interface AircraftService {

    AircraftResponse createAircraft(AircraftRequest request, Long ownerId);
    AircraftResponse getById(Long id);
    List<AircraftResponse> listAllAircraftByOwner(Long ownerId);
    AircraftResponse updateAircraft
            (Long id, AircraftRequest request, Long ownerId);
    void deleteAircraft(Long id, Long ownerId);

}
