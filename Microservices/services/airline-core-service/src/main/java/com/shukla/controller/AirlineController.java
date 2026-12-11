package com.shukla.controller;

import com.shukla.enums.AirlineStatus;
import com.shukla.payload.response.AirlineDropdownItem;
import com.shukla.payload.request.AirlineRequest;
import com.shukla.payload.response.AirlineResponse;
import com.shukla.payload.response.ApiResponse;
import com.shukla.service.AirlineService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/airlines")
@RequiredArgsConstructor
public class AirlineController {

    private final AirlineService airlineService;

    @PostMapping
    public ResponseEntity<AirlineResponse> createAirline
            (@Valid @RequestBody AirlineRequest request,
             @RequestHeader("X-User-Id") Long userId) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(airlineService.createAirline
                        (request, userId));
    }

    @GetMapping("/admin")
    public ResponseEntity<AirlineResponse> getAirlineByOwner
            (@RequestHeader("X-User-Id") Long userId){
        return ResponseEntity.ok(airlineService.getAirlineByOwner(userId));
    }

    @GetMapping
    public ResponseEntity<Page<AirlineResponse>> getAllAirlines
            (Pageable pageable){
        return ResponseEntity.ok(airlineService.getAllAirlines(pageable));
    }

    @GetMapping("/dropdown")
    public ResponseEntity<List<AirlineDropdownItem>>
    getAirlinesFromDropdown(){
        return ResponseEntity.ok(airlineService.getAirlineDropdown());
    }

    @PutMapping
    public ResponseEntity<AirlineResponse> updateAirline(
            @Valid @RequestBody AirlineRequest request,
            @RequestHeader("X-User-Id") Long id
    ){
        return ResponseEntity.ok(airlineService.updateAirline(request,id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteAirline
            (@PathVariable Long id, @RequestHeader("X-User-Id")Long userId){
        airlineService.deleteAirline(id,userId);
        return ResponseEntity.ok(
                new ApiResponse("Airline Deleted Successfully"));
    }

    @PostMapping("/{id}/approve")
    public ResponseEntity<AirlineResponse> approveAirline
            (@PathVariable Long id){
        return ResponseEntity.ok(airlineService
                .changeStatusByAdmin(id,AirlineStatus.ACTIVE));
    }

    @PostMapping("/{id}/suspend")
    public ResponseEntity<AirlineResponse> suspendAirline
            (@PathVariable Long id){
        return ResponseEntity.ok(airlineService
                .changeStatusByAdmin(id,AirlineStatus.INACTIVE));
    }

    @PostMapping("/{id}/ban")
    public ResponseEntity<AirlineResponse> banAirline
            (@PathVariable Long id){
        return ResponseEntity.ok(airlineService
                .changeStatusByAdmin(id,AirlineStatus.BANNED));
    }

}
