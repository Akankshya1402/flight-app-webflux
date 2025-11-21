package com.flightapp.webflux.repository;

import com.flightapp.webflux.entity.Flight;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

import java.time.LocalDateTime;

public interface FlightRepository extends ReactiveCrudRepository<Flight, Long> {

    Flux<Flight> findByFromLocationAndToLocationAndDepartureTimeBetween(
            String fromLocation,
            String toLocation,
            LocalDateTime start,
            LocalDateTime end
    );
}
