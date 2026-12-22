package com.shukla.service;

import com.shukla.payload.request.SeatMapRequest;
import com.shukla.payload.response.SeatMapResponse;

public interface SeatMapService {

    SeatMapResponse createSeatMap(Long airlineId, SeatMapRequest request);
    SeatMapResponse getSeatMapById(Long id);
    SeatMapResponse getSeatMapByCabinClass(Long cabinId);
    SeatMapResponse updateSeatMap(Long id, SeatMapRequest request);
    void deleteSeatMap(Long id);
}
