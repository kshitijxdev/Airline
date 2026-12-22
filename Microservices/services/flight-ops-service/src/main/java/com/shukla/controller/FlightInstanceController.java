package com.shukla.controller;

import com.shukla.payload.request.FlightInstanceRequest;
import com.shukla.payload.response.ApiResponse;
import com.shukla.payload.response.FlightInstanceResponse;
import com.shukla.service.FlightInstanceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Pageable;
import java.time.LocalDate;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/flight-instances")
public class FlightInstanceController {

    private final FlightInstanceService flightInstanceService;

    @PostMapping
    public ResponseEntity<FlightInstanceResponse> createFlightInstance
            (@Valid @RequestBody FlightInstanceRequest request,
             @RequestHeader("X-Airline-Id") Long airlineId){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(flightInstanceService
                        .createFlightInstance(airlineId,request));
    }

    @GetMapping
    public ResponseEntity<Page<FlightInstanceResponse>> getFlightInstanceById(
            @RequestHeader("X-Header-Id")Long airlineId,
            @RequestParam(required = false) Long departureAirportId,
            @RequestParam(required = false) Long arrivalAirportId,
            @RequestParam(required = false) Long flightId,
            @RequestParam(required = false) LocalDate onDate,
            Pageable pageable
            ){
        return ResponseEntity.ok(flightInstanceService.getByAirlineId(
                airlineId, departureAirportId, arrivalAirportId, flightId,
                onDate, pageable
        ));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FlightInstanceResponse> updateFlightInstance(
            @PathVariable Long id,
            @RequestBody FlightInstanceRequest request){
        return ResponseEntity.ok(flightInstanceService
                .updateFlightInstance(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteFlightInstance
            (@PathVariable Long id){
        return ResponseEntity.ok(flightInstanceService
                .deleteFlightInstance(id));
    }

}
