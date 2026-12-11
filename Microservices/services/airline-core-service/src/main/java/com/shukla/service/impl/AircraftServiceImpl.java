package com.shukla.service.impl;

import com.shukla.mapper.AircraftMapper;
import com.shukla.model.Aircraft;
import com.shukla.model.Airline;
import com.shukla.payload.request.AircraftRequest;
import com.shukla.payload.response.AircraftResponse;
import com.shukla.repository.AircraftRepository;
import com.shukla.repository.AirlineRepository;
import com.shukla.service.AircraftService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AircraftServiceImpl implements AircraftService {

    private final AircraftRepository aircraftRepository;
    private final AirlineRepository airlineRepository;


    @Override
    public AircraftResponse createAircraft(
            AircraftRequest request, Long ownerId) {

        Airline airline = airlineRepository.findByOwnerId(ownerId)
                .orElseThrow(()-> new RuntimeException(""));

        Aircraft aircraft = AircraftMapper.toEntity(request, airline);

        if(aircraftRepository.existsByCode(aircraft.getCode())){
            throw new RuntimeException
                    ("Code already exist with another aircraft");
        }
        if(aircraft.getSeatingCapacity()<aircraft.getTotalSeats()){
            throw new RuntimeException
                    ("Seating capacity can't exceed to total seat");
        }
        return AircraftMapper.toResponse(
                aircraftRepository.save(aircraft));

    }

    @Override
    public AircraftResponse getById(Long id) {
        Aircraft aircraft = aircraftRepository.findById(id).orElseThrow(()->
                new RuntimeException("Aircraft not eixst with id "+id));
        return AircraftMapper.toResponse(aircraft);
    }

    @Override
    public List<AircraftResponse> listAllAircraftByOwner(Long ownerId) {
        Airline airline = airlineRepository.findByOwnerId(ownerId)
                .orElseThrow(()-> new RuntimeException
                        ("This owner don't have airline"));

        return aircraftRepository.findByAirlineId(airline.getId())
                .stream().map(AircraftMapper::toResponse).toList();

    }

    @Override
    public AircraftResponse updateAircraft(Long id, AircraftRequest request,
                                           Long ownerId) {
        Airline airline= airlineRepository.findByOwnerId(ownerId)
                .orElseThrow(()->new RuntimeException
                        ("This owner don't have airline"));

        Aircraft aircraft = aircraftRepository
                .findByIdAndAirlineId(id,airline.getId());

        if(aircraft==null){
            throw new RuntimeException("Aircraft not exist with id");
        }
        if(request.getCode()!=null &&
                !aircraft.getCode().equals(request.getCode()) &&
                aircraftRepository.existsByCode(request.getCode())){
            throw new RuntimeException
                    ("Code already exist with another aircraft");
        }
        AircraftMapper.updateEntity(aircraft,request);

        return AircraftMapper.toResponse(aircraftRepository.save(aircraft));
    }

    @Override
    public void deleteAircraft(Long id, Long ownerId) {

        Airline airline = airlineRepository.findByOwnerId(ownerId)
                .orElseThrow(()-> new RuntimeException
                        ("This owner don't have airline"));

        Aircraft aircraft = aircraftRepository
                .findByIdAndAirlineId(id,airline.getId());
        if(aircraft==null){
            throw new RuntimeException("Aircraft not exist with id");
        }
        aircraftRepository.delete(aircraft);
    }
}
