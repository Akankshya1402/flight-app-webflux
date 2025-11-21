package com.flightapp.webflux.controller;

import com.flightapp.webflux.entity.Airline;
import com.flightapp.webflux.entity.Flight;
import com.flightapp.webflux.repository.AirlineRepository;
import com.flightapp.webflux.repository.FlightRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequiredArgsConstructor
@RequestMapping("/debug/db")
public class DebugController {

    private final AirlineRepository airlineRepo;
    private final FlightRepository flightRepo;

    @GetMapping("/airlines")
    public Flux<Airline> getAllAirlines() {
        return airlineRepo.findAll();
    }

    @GetMapping("/flights")
    public Flux<Flight> getAllFlights() {
        return flightRepo.findAll();
    }
}
