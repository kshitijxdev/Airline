package com.shukla.service.impl;

import com.shukla.enums.AirlineStatus;
import com.shukla.mapper.AirlineMapper;
import com.shukla.model.Airline;
import com.shukla.payload.response.AirlineDropdownItem;
import com.shukla.payload.request.AirlineRequest;
import com.shukla.payload.response.AirlineResponse;
import com.shukla.repository.AirlineRepository;
import com.shukla.service.AirlineService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AirlineServiceImpl implements AirlineService {

    private final AirlineRepository airlineRepository;

    @Override
    public AirlineResponse createAirline(AirlineRequest request, Long ownerId) {
        Airline airline = AirlineMapper.toEntity(request, ownerId);
        Airline savedAirline = airlineRepository.save(airline);

        return AirlineMapper.toResponse(savedAirline);
    }

    @Override
    public AirlineResponse getAirlineByOwner(Long ownerId) {
        Airline airline = airlineRepository.findByOwnerId(ownerId)
                .orElseThrow(()->
                        new RuntimeException
                                ("Airline not found with ownerId "+
                                        ownerId));
        return AirlineMapper.toResponse(airline);
    }

    @Override
    public AirlineResponse getAirlineById(Long id) {
        Airline airline = airlineRepository.findById(id)
                .orElseThrow(()-> new
                        RuntimeException
                        ("Airline not found with Id "+id));

        return AirlineMapper.toResponse(airline);
    }

    @Override
    public AirlineResponse updateAirline
            (AirlineRequest request, Long ownerId) {
        Airline airline = airlineRepository.findByOwnerId(ownerId)
                .orElseThrow(()-> new RuntimeException
                        ("Airline not found with ownerId "+ownerId));

        AirlineMapper.updateEntity(request,airline);
        Airline savedAirline = airlineRepository.save(airline);
        return AirlineMapper.toResponse(savedAirline);
    }

    @Override
    public Page<AirlineResponse> getAllAirlines(Pageable pageable) {
        return airlineRepository.findAll(pageable)
                .map(AirlineMapper::toResponse);
    }

    @Override
    public void deleteAirline(Long id, Long ownerId) {
        Airline airline = airlineRepository.findByOwnerId(ownerId)
                .orElseThrow(()->new RuntimeException
                        ("Airline not found with ownerId "+id));

        if(!airline.getOwnerId().equals(ownerId)){
            throw new RuntimeException
                    ("Unauthorized: You do not own this airline");
        }
        airlineRepository.delete(airline);
    }

    @Override
    public AirlineResponse changeStatusByAdmin
            (Long airlineId, AirlineStatus status) {
        Airline airline = airlineRepository.findById(airlineId)
                .orElseThrow(()-> new RuntimeException
                        ("Airline not found with Id "+airlineId));
        airline.setStatus(status);
        Airline updatedAirline = airlineRepository.save(airline);
        return AirlineMapper.toResponse(updatedAirline);
    }

    @Override
    public List<AirlineDropdownItem> getAirlineDropdown
            () {
        return airlineRepository.findByStatus
                        (AirlineStatus.ACTIVE)
                .stream()
                .map(status->
                        AirlineDropdownItem.builder()
                                .id(status.getId())
                                .name(status.getName())
                                .iataCode(status.getIataCode())
                                .logoUrl(status.getLogoUrl())
                                .country(status.getCountry())
                                .build()).toList();
    }
}
