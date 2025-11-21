package com.flightapp.webflux.service;

import com.flightapp.webflux.dto.FlightSearchRequest;
import com.flightapp.webflux.entity.Airline;
import com.flightapp.webflux.entity.Flight;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface FlightService {

    Mono<Airline> addAirline(Airline airline);

    Mono<Flight> addFlight(Flight flight);

    Flux<Flight> searchFlights(FlightSearchRequest request);

    Mono<Flight> getFlightById(Long id);
}
