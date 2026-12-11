package com.shukla.service.impl;

import com.shukla.mapper.AirportMapper;
import com.shukla.model.Airport;
import com.shukla.model.City;
import com.shukla.payload.request.AirportRequest;
import com.shukla.payload.response.AirportResponse;
import com.shukla.repository.AirportRepository;
import com.shukla.repository.CityRepository;
import com.shukla.service.AirportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class AirportServiceImpl implements AirportService {

    private final AirportRepository airportRepository;
    private final CityRepository cityRepository;

    @Override
    public AirportResponse createAirport(AirportRequest request) throws RuntimeException {
        if(airportRepository
                .findByIataCode(request.getIataCode()).isPresent()){
            throw new RuntimeException("Airport with IATA code already exists");
        }
        City city = cityRepository.findById(request.getCityId())
                .orElseThrow(()-> new RuntimeException("City not found."));

        Airport airport = AirportMapper.toEntity(request);
        airport.setCity(city);
        Airport savedAirport = airportRepository.save(airport);


        return AirportMapper.toResponse(savedAirport);
    }

    @Override
    public AirportResponse getAirportById(Long id) throws RuntimeException {
        Airport airport = airportRepository.findById(id)
                .orElseThrow(()-> new RuntimeException
                        ("Airport not exist with provided id"));

        return AirportMapper.toResponse(airport);
    }

    @Override
    public List<AirportResponse> getAllAirports() {
        return airportRepository.findAll().stream()
                .map(AirportMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public AirportResponse updateAirport(Long id, AirportRequest request) throws RuntimeException {
        Airport existingAirport = airportRepository.findById(id)
                .orElseThrow(()-> new
                        RuntimeException("airport not exist with id: "+id));

        if(request.getIataCode()!=null &&
                !existingAirport.getIataCode().equals(request.getIataCode())
                && airportRepository.existsByIataCode(request.getIataCode())){
            throw new RuntimeException("Airport with IATA Code Already Exist");
        }
        if(request.getCityId()!=null &&
                (existingAirport.getCity()==null
                || !existingAirport.getCity().getId().equals(request.getCityId()))){

            City city = cityRepository.findById(request.getCityId())
                    .orElseThrow(()-> new RuntimeException
                            ("City not found with id: "+request.getCityId()));

            existingAirport.setCity(city);
        }

        AirportMapper.updateEntity(request, existingAirport);

        return AirportMapper.toResponse(existingAirport);
    }

    @Override
    public void deleteAirport(Long id) throws RuntimeException {
        Airport airport = airportRepository.findById(id).orElseThrow(
                ()-> new RuntimeException("Airport not exist with provided id")
        );
        airportRepository.delete(airport);
    }

    @Override
    public List<AirportResponse> getAirportByCity(Long cityId) {
        return airportRepository.findByCityId(cityId).stream()
                .map(AirportMapper::toResponse)
                .collect(Collectors.toList());
    }

}
