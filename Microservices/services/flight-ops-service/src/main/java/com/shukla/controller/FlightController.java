package com.shukla.controller;

import com.shukla.enums.FlightStatus;
import com.shukla.payload.request.FlightRequest;
import com.shukla.payload.response.ApiResponse;
import com.shukla.payload.response.FlightResponse;
import com.shukla.service.FlightService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/flights")
public class FlightController {

    private final FlightService flightService;

    @PostMapping
    public ResponseEntity<FlightResponse> createFlight
            (@Valid @RequestBody FlightRequest request,
             @RequestHeader("Airline-Id") Long airlineId){

        return ResponseEntity.status(HttpStatus.CREATED).body
                (flightService.createFlight(airlineId, request));

    }

    @GetMapping("/{id}")
    public ResponseEntity<FlightResponse> getFlightById
            (@PathVariable Long id){
        return ResponseEntity.ok(flightService.getFlightById(id));
    }

    @GetMapping("/airline")
    public ResponseEntity<Page<FlightResponse>> getFlightsByAirline(
            @RequestHeader("Airline-Id") Long airlineId,
            @RequestParam(required = false) Long departureAirportId,
            @RequestParam(required = false) Long arrivalAirportId,
            Pageable pageable){
        return ResponseEntity.ok(flightService.getFlightsByAirline
                (airlineId, departureAirportId, arrivalAirportId, pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FlightResponse> updateFlight
            (@PathVariable Long id,
             @RequestBody FlightRequest request){
        return ResponseEntity.ok(flightService.updateFlight(id, request));
    }

    @PatchMapping("/status/{id}")
    public ResponseEntity<FlightResponse> changeStatus(@PathVariable Long id,
            @RequestBody FlightStatus status){
        return ResponseEntity.ok(flightService.changeStatus(id, status));
    }

    public ResponseEntity<ApiResponse> deleteFlight
            (@PathVariable Long id,
             @RequestHeader("Airline-Id") Long airlineId){
        return ResponseEntity.ok(new ApiResponse("Deleted successfully"));
    }

}
