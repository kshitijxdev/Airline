package com.shukla.repository;

import com.shukla.model.Fare;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FareRepository extends JpaRepository<Fare,Long> {

    Boolean existsByFlightIdAndCabinClassIdAndName
            (Long flightId, Long cabinClassId, String name);

    List<Fare> findByFlightIdAndCabinClassId(Long flightId,
                                               Long cabinClassId);

    List<Fare> findByFlightIdInAndCabinClassId(List<Long> flightId,
                                                  Long cabinClassId);

    boolean existsByFlightIdAndCabinClassIdAndNameAndIdNot(Long flightId,
                                                          Long cabinClassId,
                                                          String name,
                                                          Long id
                                                          );

}
