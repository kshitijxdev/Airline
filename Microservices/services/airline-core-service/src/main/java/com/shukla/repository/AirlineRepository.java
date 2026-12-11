package com.shukla.repository;

import com.shukla.enums.AirlineStatus;
import com.shukla.model.Airline;
import com.shukla.payload.response.AirlineDropdownItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AirlineRepository extends JpaRepository<Airline, Long> {

    Optional<Airline> findByOwnerId(Long id);
    List<AirlineDropdownItem> findByStatus(AirlineStatus status);

}
