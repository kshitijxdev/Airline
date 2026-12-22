package com.shukla.repository;

import com.shukla.enums.CabinClassType;
import com.shukla.model.CabinClass;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface CabinClassRepository extends JpaRepository<CabinClass, Long>
{

    List<CabinClass> findByAircraftId(Long aircraftid);
    CabinClass findByAircraftIdAndName(Long aircraftId, CabinClassType name);
    Boolean existsByCodeAndAircraftId(String code, Long aircraftId);
    Boolean existsByCodeAndAircraftIdAndIdNot(String code,
                                           Long aircraftId, Long id);
}
