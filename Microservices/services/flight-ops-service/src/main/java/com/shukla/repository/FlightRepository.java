package com.shukla.repository;

import com.shukla.model.Flight;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Pageable;
import java.util.Optional;

public interface FlightRepository extends JpaRepository<Flight, Long> {

    Page<Flight> findByAirlineId(Long airlineId, Pageable pageable);
    boolean existsByFlightNumber(String flightNumebr);

    Page<Flight> findByAirlineIdAndDepartureAirportIdAndArrivalAirportId(
            Long airlineId, Long departureAirportId,
            Long arrivalAirportId, Pageable pageable);

    boolean existsByFlightNumberAndIdNot(String flightNumber, Long id);
    Optional<Flight> findByAirlineIdandId(Long airlineId, Long id);
}
