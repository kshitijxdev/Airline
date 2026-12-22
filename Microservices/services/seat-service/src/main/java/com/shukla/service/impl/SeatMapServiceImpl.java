package com.shukla.service.impl;

import com.shukla.mapper.SeatMapMapper;
import com.shukla.model.CabinClass;
import com.shukla.model.SeatMap;
import com.shukla.payload.request.SeatMapRequest;
import com.shukla.payload.response.SeatMapResponse;
import com.shukla.repository.CabinClassRepository;
import com.shukla.repository.SeatMapRepository;
import com.shukla.service.SeatMapService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.management.RuntimeMBeanException;

@Service
@RequiredArgsConstructor
public class SeatMapServiceImpl implements SeatMapService {

    private final SeatMapRepository seatMapRepository;
    private final CabinClassRepository cabinClassRepository;

    @Override
    public SeatMapResponse createSeatMap(Long airlineId,
                                         SeatMapRequest request) {

        CabinClass cabinClass = cabinClassRepository
                .findById(request.getCabinClassId()).orElseThrow(()->
                        new RuntimeException
                                ("Cabin class not found with given ID"));
        if(seatMapRepository.existsByAirlineIdAndCabinClassIdAndName
                (airlineId, request.getCabinClassId(), request.getName()))
        {
            throw new RuntimeException
                    ("Cabin class already exists with given name");
        }
        SeatMap seatMap = SeatMapMapper.toEntity(request,cabinClass);
        seatMap.setAirlineId(airlineId);
        return SeatMapMapper.toResponse(seatMapRepository.save(seatMap));
    }

    @Override
    public SeatMapResponse getSeatMapById(Long id) {
        SeatMap seatMap = seatMapRepository.findById(id).orElseThrow(()->
                new RuntimeException("Seat map not found with id"));
        return SeatMapMapper.toResponse(seatMap);
    }

    @Override
    public SeatMapResponse getSeatMapByCabinClass(Long cabinId) {
        SeatMap seatMap = seatMapRepository.findByCabinClassId(cabinId);

        return SeatMapMapper.toResponse(seatMap);
    }

    @Override
    public SeatMapResponse updateSeatMap(Long id, SeatMapRequest request){
        SeatMap seatMap = seatMapRepository.findById(id).orElseThrow(()->
                new RuntimeException("Seat map not found with id"));
        SeatMapMapper.updateEntity(request,seatMap);
        return SeatMapMapper.toResponse(seatMapRepository.save(seatMap));
    }

    @Override
    public void deleteSeatMap(Long id) {

        SeatMap seatMap = seatMapRepository.findById(id).orElseThrow(()->
                new RuntimeException("Seat map not found with id"));
        seatMapRepository.delete(seatMap);

    }
}
