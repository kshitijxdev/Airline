package com.shukla.controller;

import com.shukla.enums.CabinClassType;
import com.shukla.payload.request.CabinClassRequest;
import com.shukla.payload.response.ApiResponse;
import com.shukla.payload.response.CabinClassResponse;
import com.shukla.service.CabinClassService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cabin-classes")
@RequiredArgsConstructor
public class CabinClassController {

    private final CabinClassService cabinClassService;

    @PostMapping
    public ResponseEntity<CabinClassResponse> createCabinClass
            (@Valid @RequestBody CabinClassRequest request){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(cabinClassService.createCabinClass(request));

    }

    @GetMapping("/{id}")
    public ResponseEntity<CabinClassResponse> getCabinClassById
            (@PathVariable Long id){

        return ResponseEntity.ok(cabinClassService.getCabinClassById(id));

    }

    @GetMapping("/aircraft/{id}/name/{cabinClass}")
    public ResponseEntity<CabinClassResponse>
    getCabinClassByAircraftIdAndName(@PathVariable Long id,
                                     @PathVariable CabinClassType cabinClass)
    {

        return ResponseEntity.ok(cabinClassService
                .getByAircraftIdAndName(id,cabinClass));

    }

    @GetMapping("/aircraft/{aircraftId}")
    public  ResponseEntity<List<CabinClassResponse>>
    getCabinClassByAircraftId(@PathVariable Long aircraftId){

        return ResponseEntity.ok(cabinClassService
                .getCabinClassesByAircraftId(aircraftId));

    }

    @PutMapping("/{id}")
    public ResponseEntity<CabinClassResponse> updateCabinClass(
            @PathVariable Long id,@Valid
            @RequestBody CabinClassRequest request){

        return ResponseEntity.ok(cabinClassService.updateCabinClass
                (id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteCabinClass(@PathVariable Long id){
        return ResponseEntity.ok(new ApiResponse("Deleted successfully"));
    }
}
