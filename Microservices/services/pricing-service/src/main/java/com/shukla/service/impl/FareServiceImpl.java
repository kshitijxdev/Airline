package com.shukla.service.impl;

import com.shukla.mapper.FareMapper;
import com.shukla.model.Fare;
import com.shukla.payload.request.FareRequest;
import com.shukla.payload.response.FareResponse;
import com.shukla.repository.FareRepository;
import com.shukla.service.FareService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FareServiceImpl implements FareService {

    private final FareRepository fareRepository;

    @Override
    public FareResponse createFare(FareRequest request) {
        if(fareRepository.existsByFlightIdAndCabinClassIdAndName(
                request.getFlightId(),
                request.getCabinClassId(),
                request.getName()
        )){
            throw new RuntimeException
                    ("fare already exist with provided name");
        }

        Fare saved = fareRepository.save(FareMapper.toEntity(request));

        return FareMapper.toResponse(saved);
    }

    @Override
    public FareResponse getFareById(Long id) {
        Fare fare = fareRepository.findById(id).orElseThrow(()->
                new RuntimeException("Fare not found with given id"));

        return FareMapper.toResponse(fare);
    }

    @Override
    public List<FareResponse> getFaresByFlightIdAndCabinClassId
            (Long flightId, Long cabinClassId) {
        return fareRepository.findByFlightIdAndCabinClassId
                (flightId, cabinClassId).stream()
                .map(FareMapper::toResponse).toList();
    }

    @Override
    public FareResponse updateFare(Long id, FareRequest request) {
        Fare fare = fareRepository.findById(id).orElseThrow(()->
                new RuntimeException("Fare not found with given ID"));

        boolean duplicateExists = fareRepository
                .existsByFlightIdAndCabinClassIdAndNameAndIdNot(
                request.getFlightId(),
                request.getCabinClassId(),
                request.getName(),
                id
        );

        if (duplicateExists) {
            throw new IllegalStateException(
                    "A fare with this name already exists " +
                            "for the given flight and cabin class"
            );
        }
        FareMapper.updateEntity(request,fare);
        Fare updated = fareRepository.save(fare);
        return FareMapper.toResponse(updated);
    }

    @Override
    public void deleteFare(Long id) {

        Fare fare = fareRepository.findById(id).orElseThrow(()->
                new RuntimeException("Fare not found with given ID"));
        fareRepository.delete(fare);
    }

    @Override
    public List<Fare> getFares() {
        return fareRepository.findAll();
    }

    @Override
    public Map<Long, FareResponse> getLowestFarePerFlight
            (List<Long> flightIds, Long cabinClassId) {
        if(flightIds==null || flightIds.isEmpty())return Map.of();

        List<Fare> fares = fareRepository
                .findByFlightIdInAndCabinClassId(flightIds, cabinClassId);

//        Map<Long, FareResponse> result = fares.stream()
//                .collect(Collectors.toMap(Fare::getFlightId,fare->
//                        fare,(existing, candidate)->);
        return null;
    }

    @Override
    public Map<Long, FareResponse> getFareByIds(List<Long> ids) {
        List<Fare> fares = fareRepository.findAllById(ids);
        return fares.stream().collect(Collectors.toMap(Fare::getId,
                FareMapper::toResponse));
    }
}
