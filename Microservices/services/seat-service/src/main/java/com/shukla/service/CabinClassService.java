package com.shukla.service;

import com.shukla.enums.CabinClassType;
import com.shukla.payload.request.CabinClassRequest;
import com.shukla.payload.response.CabinClassResponse;

import java.util.List;

public interface CabinClassService {

    CabinClassResponse createCabinClass(CabinClassRequest request);

    CabinClassResponse getCabinClassById(Long id);

    List<CabinClassResponse> getCabinClassesByAircraftId(Long aircraftId);

    CabinClassResponse getByAircraftIdAndName(Long aircraftId,
                                              CabinClassType name);

    CabinClassResponse updateCabinClass(Long id, CabinClassRequest request);

    void deleteCabinClass(Long id);

}
