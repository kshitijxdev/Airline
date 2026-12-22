package com.shukla.service;

import com.shukla.model.Fare;
import com.shukla.payload.request.FareRequest;
import com.shukla.payload.response.FareResponse;

import java.util.List;
import java.util.Map;

public interface FareService {

    FareResponse createFare(FareRequest request);
    FareResponse getFareById(Long id);
    List<FareResponse> getFaresByFlightIdAndCabinClassId
            (Long flightId, Long cabinClassId);
    FareResponse updateFare(Long id, FareRequest request);
    void deleteFare(Long id);
    List<Fare> getFares();
    Map<Long,FareResponse> getLowestFarePerFlight
            (List<Long> flightIds, Long cabinClassId);
    Map<Long, FareResponse> getFareByIds(List<Long> ids);

}
