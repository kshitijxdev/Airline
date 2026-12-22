package com.shukla.repository;

import com.shukla.model.SeatMap;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SeatMapRepository extends JpaRepository<SeatMap, Long> {

    SeatMap findByCabinClassId(Long cabinClassId);
    Boolean existsByAirlineIdAndCabinClassIdAndName
            (Long airlineId, Long cabinClassId, String name);


}
