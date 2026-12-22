package com.shukla.service.impl;

import com.shukla.mapper.FlightScheduleMapper;
import com.shukla.model.Flight;
import com.shukla.model.FlightSchedule;
import com.shukla.payload.request.FlightInstanceRequest;
import com.shukla.payload.request.FlightScheduleRequest;
import com.shukla.payload.response.FlightScheduleResponse;
import com.shukla.repository.FlightRepository;
import com.shukla.repository.FlightScheduleRepository;
import com.shukla.service.FlightScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FlightScheduleServiceImpl implements FlightScheduleService {

    private final FlightScheduleRepository flightScheduleRepository;
    private final FlightRepository flightRepository;

    @Override
    public FlightScheduleResponse createFlightSchedule
            (Long userId, FlightScheduleRequest request) {
        Flight flight =  flightRepository.findById(userId).orElseThrow(()->
                new RuntimeException("Flight not found with given id"));

        if(request.getEndDate().isBefore(request.getStartDate())){
            throw new RuntimeException("End date is before start date");
        }

        FlightSchedule flightSchedule = FlightScheduleMapper
                .toEntity(request, flight);
        FlightSchedule savedSchedule = flightScheduleRepository
                .save(flightSchedule);

        List<DayOfWeek> operatingDays = savedSchedule.getOperatingDays();

        LocalDate startDate = savedSchedule.getStartDate();
        LocalDate endDate = savedSchedule.getEndDate();

        FlightInstanceRequest flightInstanceRequest =
                FlightInstanceRequest.builder()
                        .scheduleId(savedSchedule.getId())

                        .build();
    }

    @Override
    public FlightScheduleResponse getFlightScheduleById(Long id) {
        return null;
    }

    @Override
    public List<FlightScheduleResponse> getFlightScheduleByAirline(Long flightId) {
        return List.of();
    }

    @Override
    public FlightScheduleResponse updateFlightScheduleByAirline(Long userId) {
        return null;
    }

    @Override
    public void deleteFlightSchedule(Long id) {

    }
}
