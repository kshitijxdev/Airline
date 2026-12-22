package com.shukla.controller;

import com.shukla.mapper.SeatMapMapper;
import com.shukla.payload.request.SeatMapRequest;
import com.shukla.payload.response.ApiResponse;
import com.shukla.payload.response.SeatMapResponse;
import com.shukla.service.SeatMapService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/seat-maps")
public class SeatMapController {

    private final SeatMapService seatMapService;

    @PostMapping
    public ResponseEntity<SeatMapResponse> createSeatMap
            (@Valid @RequestBody SeatMapRequest request,
             @RequestHeader("X-Airline-Id") Long airlineId){

        return ResponseEntity.status(HttpStatus.CREATED).body(
                seatMapService.createSeatMap(airlineId, request));

    }

    @GetMapping("{id}")
    public ResponseEntity<SeatMapResponse> getSeatMapById
            (@PathVariable Long id){

        return ResponseEntity.ok(seatMapService.getSeatMapById(id));

    }

    @GetMapping("/cabin-class/{cabinClassId}")
    public ResponseEntity<SeatMapResponse> getSeatMapsByCabinClass
            (@PathVariable Long cabinClassId){

        return ResponseEntity.ok(seatMapService.getSeatMapByCabinClass
                (cabinClassId));

    }

    @PutMapping("{id}")
    public ResponseEntity<SeatMapResponse> updateSeatMap
            (@PathVariable Long id,
             @Valid @RequestBody SeatMapRequest request){

        return ResponseEntity.ok(seatMapService.updateSeatMap(id, request));

    }

    @DeleteMapping("{id}")
    public ResponseEntity<ApiResponse> deleteSeatMap(@PathVariable Long id){

        seatMapService.deleteSeatMap(id);
        return ResponseEntity.ok(new ApiResponse("Seat map deleted"));

    }

}
