package com.shukla.service;

import com.shukla.enums.AirlineStatus;
import com.shukla.payload.response.AirlineDropdownItem;
import com.shukla.payload.request.AirlineRequest;
import com.shukla.payload.response.AirlineResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface AirlineService {

    AirlineResponse createAirline(AirlineRequest request, Long ownerId);
    AirlineResponse getAirlineByOwner(Long ownerId);
    AirlineResponse getAirlineById(Long Id);
    AirlineResponse updateAirline(AirlineRequest request, Long ownerId);
    Page<AirlineResponse> getAllAirlines(Pageable pageable);
    void deleteAirline(Long id, Long ownerId);
    AirlineResponse changeStatusByAdmin(Long airlineId, AirlineStatus status);
    List<AirlineDropdownItem> getAirlineDropdown();

}
