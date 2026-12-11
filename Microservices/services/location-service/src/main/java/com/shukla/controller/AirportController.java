package com.shukla.controller;

import com.shukla.payload.request.AirportRequest;
import com.shukla.payload.response.AirportResponse;
import com.shukla.payload.response.ApiResponse;
import com.shukla.service.AirportService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/airports")
public class AirportController {

    private final AirportService airportService;

    @PostMapping
    public ResponseEntity<AirportResponse> createAirport(
            @Valid @RequestBody AirportRequest airportRequest){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(airportService.createAirport(airportRequest));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AirportResponse> getAirportById
            (@PathVariable Long id) throws Exception {
        return  ResponseEntity.ok(airportService.getAirportById(id));
    }

    @GetMapping("/city/{cityId}")
    public ResponseEntity<List<AirportResponse>>
    getAirportByCityId(@PathVariable Long cityId){
        return ResponseEntity.ok(airportService.getAirportByCity(cityId));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<AirportResponse> updateAirport
            (@PathVariable Long id, @Valid @RequestBody AirportRequest request) throws Exception {
        return ResponseEntity.ok(airportService.updateAirport(id,request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteAirport(@PathVariable Long id){
        return ResponseEntity
                .ok(new ApiResponse("Airport deleted successfully"));
    }
}
