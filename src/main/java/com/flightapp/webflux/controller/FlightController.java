package com.flightapp.webflux.controller;

import com.flightapp.webflux.dto.FlightSearchRequest;
import com.flightapp.webflux.entity.Airline;
import com.flightapp.webflux.entity.Flight;
import com.flightapp.webflux.service.FlightService;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1.0/flight")
public class FlightController {

    private final FlightService flightService;

    public FlightController(FlightService flightService) {
        this.flightService = flightService;
    }

    @PostMapping("/airline/add")
    public Mono<Airline> addAirline(@RequestBody Airline airline) {
        return flightService.addAirline(airline);
    }

    @PostMapping("/airline/inventory/add")
    public Mono<Flight> addFlight(@RequestBody Flight flight) {
        return flightService.addFlight(flight);
    }

    @PostMapping("/search")
    public Flux<Flight> searchFlights(@RequestBody FlightSearchRequest req) {
        return flightService.searchFlights(req);
    }

    @GetMapping("/get/{id}")
    public Mono<Flight> getFlight(@PathVariable Long id) {
        return flightService.getFlightById(id);
    }
}
