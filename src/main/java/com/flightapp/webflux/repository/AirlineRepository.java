package com.flightapp.webflux.repository;

import com.flightapp.webflux.entity.Airline;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

public interface AirlineRepository extends ReactiveCrudRepository<Airline, Long> {
}
