package com.shukla.controller;

import com.shukla.payload.request.AircraftRequest;
import com.shukla.payload.response.AircraftResponse;
import com.shukla.payload.response.ApiResponse;
import com.shukla.service.AircraftService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/aircrafts")
@RequiredArgsConstructor
public class AircraftController {

    private final AircraftService aircraftService;

    @PostMapping
    public ResponseEntity<AircraftResponse> createAircraft
            (@Valid @RequestBody AircraftRequest request,
             @RequestHeader("X-User-Id") Long userId){
        return ResponseEntity.status(HttpStatus.CREATED).body(
                (aircraftService.createAircraft(request, userId)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AircraftResponse> getAircraftById(@PathVariable Long id){
        return ResponseEntity.ok(aircraftService.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<AircraftResponse>> listAllAircrafts
            (@RequestHeader("X-User-Id") Long userId){
        return ResponseEntity.ok(aircraftService
                .listAllAircraftByOwner(userId));
    }


    @PutMapping("/{id}")
    public ResponseEntity<AircraftResponse> updateAircraft
            (@PathVariable Long id,
             @RequestBody AircraftRequest request,
             @RequestHeader("X-User-Id") Long ownerId){

        return ResponseEntity
                .ok(aircraftService.updateAircraft(id,request,ownerId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse>
    deleteAircraft(@PathVariable Long id, @RequestHeader("X-User-Id") Long userId){
        aircraftService.deleteAircraft(id,userId);
        return ResponseEntity.ok(new
                ApiResponse("Aircraft deleted successfully"));
    }
}
