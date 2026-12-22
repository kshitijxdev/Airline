package com.shukla.service.impl;

import com.shukla.enums.CabinClassType;
import com.shukla.mapper.CabinClassMapper;
import com.shukla.model.CabinClass;
import com.shukla.payload.request.CabinClassRequest;
import com.shukla.payload.response.CabinClassResponse;
import com.shukla.repository.CabinClassRepository;
import com.shukla.service.CabinClassService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@RequiredArgsConstructor
@Service
public class CabinCalssServiceImpl implements CabinClassService {

    private final CabinClassRepository cabinClassRepository;

    @Override
    public CabinClassResponse createCabinClass(CabinClassRequest request)
    {

        if(cabinClassRepository.existsByCodeAndAircraftId
                (request.getCode(), request.getAircraftId())){
            throw new RuntimeException
                    ("Cabin class with code already exist");
        }
        CabinClass cabinClass = CabinClassMapper.toEntity(request);
        return CabinClassMapper.toReponse(cabinClassRepository.save
                (cabinClass));
    }

    @Override
    public CabinClassResponse getCabinClassById(Long id) {
        CabinClass cabinClass = cabinClassRepository.findById(id)
                .orElseThrow(()-> new RuntimeException
                        ("cabin class not found with id"));
        return CabinClassMapper.toReponse(cabinClass);
    }

    @Override
    public List<CabinClassResponse> getCabinClassesByAircraftId
            (Long aircraftId) {

        return cabinClassRepository.findByAircraftId(aircraftId).stream()
                .map(CabinClassMapper::toReponse)
                .toList();
    }

    @Override
    public CabinClassResponse getByAircraftIdAndName
            (Long aircraftId, CabinClassType name) {

        return CabinClassMapper.toReponse(cabinClassRepository
                .findByAircraftIdAndName(aircraftId, name));

    }

    @Override
    public CabinClassResponse updateCabinClass(Long id,
                                               CabinClassRequest request) {

        CabinClass existing = cabinClassRepository.findById(id)
                .orElseThrow(()-> new RuntimeException
                        ("Cabin class not found with id"));

        if(cabinClassRepository.existsByCodeAndAircraftIdAndIdNot(
                request.getCode().toUpperCase(),
                existing.getAircraftId(),
                existing.getId()
        )){
            throw new RuntimeException
                    ("Cabin class with code already exist");
        }

        CabinClassMapper.updateEntity(request, existing);

        return CabinClassMapper.toReponse(cabinClassRepository
                .save(existing));
    }

    @Override
    public void deleteCabinClass(Long id) {
        CabinClass cabinClass = cabinClassRepository.findById(id)
                .orElseThrow(()-> new RuntimeException
                        ("Cabin class not found with id"));

        cabinClassRepository.delete(cabinClass);
    }
}
