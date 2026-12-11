package com.shukla.repository;

import com.shukla.model.Flight;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;

import java.awt.print.Pageable;

public interface FlightRepository extends JpaRepository<Flight, Long> {

    Page<Flight> findByAirlineId(Long airlineId, Pageable pageable);

}
