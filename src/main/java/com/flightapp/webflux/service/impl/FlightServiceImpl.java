package com.flightapp.webflux.service.impl;

import com.flightapp.webflux.dto.FlightSearchRequest;
import com.flightapp.webflux.entity.Airline;
import com.flightapp.webflux.entity.Flight;
import com.flightapp.webflux.exception.ResourceNotFoundException;
import com.flightapp.webflux.repository.AirlineRepository;
import com.flightapp.webflux.repository.FlightRepository;
import com.flightapp.webflux.service.FlightService;
import org.springframework.stereotype.Service;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
public class FlightServiceImpl implements FlightService {

    private final AirlineRepository airlineRepo;
    private final FlightRepository flightRepo;

    public FlightServiceImpl(AirlineRepository airlineRepo, FlightRepository flightRepo) {
        this.airlineRepo = airlineRepo;
        this.flightRepo = flightRepo;
    }

    @Override
    public Mono<Airline> addAirline(Airline airline) {
        return airlineRepo.save(airline);
    }

    @Override
    public Mono<Flight> addFlight(Flight flight) {
        return airlineRepo.findById(flight.getAirlineId())
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Airline not found")))
                .flatMap(a -> flightRepo.save(flight));
    }

    @Override
    public Flux<Flight> searchFlights(FlightSearchRequest request) {
        LocalDateTime start = request.getDate().atStartOfDay();
        LocalDateTime end = request.getDate().atTime(23, 59, 59);

        return flightRepo.findByFromLocationAndToLocationAndDepartureTimeBetween(
                request.getFromLocation(),
                request.getToLocation(),
                start, end
        );
    }

    @Override
    public Mono<Flight> getFlightById(Long id) {
        return flightRepo.findById(id)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Flight not found")));
    }
}

