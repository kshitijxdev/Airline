package com.shukla.service;

import com.shukla.payload.request.FlightScheduleRequest;
import com.shukla.payload.response.FlightScheduleResponse;
import java.util.List;

public interface FlightScheduleService {

    FlightScheduleResponse createFlightSchedule
            (Long userId, FlightScheduleRequest request);
    FlightScheduleResponse getFlightScheduleById(Long id);
    List<FlightScheduleResponse> getFlightScheduleByAirline(Long flightId);
    FlightScheduleResponse updateFlightScheduleByAirline(Long userId);
    void deleteFlightSchedule(Long id);
}
