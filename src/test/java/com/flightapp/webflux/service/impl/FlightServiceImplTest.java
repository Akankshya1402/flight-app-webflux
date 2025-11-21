package com.flightapp.webflux.service.impl;

import com.flightapp.webflux.dto.FlightSearchRequest;
import com.flightapp.webflux.entity.Airline;
import com.flightapp.webflux.entity.Flight;
import com.flightapp.webflux.exception.ResourceNotFoundException;
import com.flightapp.webflux.repository.AirlineRepository;
import com.flightapp.webflux.repository.FlightRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;

class FlightServiceImplTest {

    private AirlineRepository airlineRepo;
    private FlightRepository flightRepo;
    private FlightServiceImpl flightService;

    @BeforeEach
    void setup() {
        airlineRepo = Mockito.mock(AirlineRepository.class);
        flightRepo = Mockito.mock(FlightRepository.class);
        flightService = new FlightServiceImpl(airlineRepo, flightRepo);
    }

    @Test
    void testAddAirline() {
        Airline a = new Airline(1L, "IndiGo", true);

        Mockito.when(airlineRepo.save(any()))
                .thenReturn(Mono.just(a));

        StepVerifier.create(flightService.addAirline(a))
                .expectNext(a)
                .verifyComplete();
    }

    @Test
    void testAddFlightWithExistingAirline() {

        Airline airline = new Airline(1L, "IndiGo", true);
        Flight f = new Flight(null, "6E101", "DEL", "BOM",
                LocalDateTime.now(), LocalDateTime.now().plusHours(2),
                5000, 180, 180, 1L);

        Mockito.when(airlineRepo.findById(1L)).thenReturn(Mono.just(airline));
        Mockito.when(flightRepo.save(any())).thenReturn(Mono.just(f));

        StepVerifier.create(flightService.addFlight(f))
                .expectNext(f)
                .verifyComplete();
    }

    @Test
    void testAddFlightMissingAirline() {
        Flight f = new Flight(null, "6E101", "DEL", "BOM",
                LocalDateTime.now(), LocalDateTime.now().plusHours(2),
                5000, 180, 180, 99L);

        Mockito.when(airlineRepo.findById(99L))
                .thenReturn(Mono.empty());

        StepVerifier.create(flightService.addFlight(f))
                .expectError(ResourceNotFoundException.class)
                .verify();
    }

    @Test
    void testSearchFlights() {
        LocalDate d = LocalDate.now();
        LocalDateTime start = d.atStartOfDay();
        LocalDateTime end = d.atTime(23, 59, 59);

        Flight f = new Flight(1L, "6E101", "DEL", "BOM",
                LocalDateTime.now(), LocalDateTime.now().plusHours(2),
                5000, 180, 180, 1L);

        Mockito.when(flightRepo
                        .findByFromLocationAndToLocationAndDepartureTimeBetween(
                                eq("DEL"), eq("BOM"), eq(start), eq(end)))
                .thenReturn(Flux.fromIterable(List.of(f)));

        StepVerifier.create(
                flightService.searchFlights(
                        new FlightSearchRequest("DEL", "BOM", d)))
                .expectNext(f)
                .verifyComplete();
    }

    @Test
    void testGetFlightByIdFound() {
        Flight f = new Flight(1L, "AI302", "DEL", "BLR",
                LocalDateTime.now(), LocalDateTime.now().plusHours(2),
                6000, 150, 120, 1L);

        Mockito.when(flightRepo.findById(1L))
                .thenReturn(Mono.just(f));

        StepVerifier.create(flightService.getFlightById(1L))
                .expectNext(f)
                .verifyComplete();
    }

    @Test
    void testGetFlightByIdNotFound() {

        Mockito.when(flightRepo.findById(99L))
                .thenReturn(Mono.empty());

        StepVerifier.create(flightService.getFlightById(99L))
                .expectError(ResourceNotFoundException.class)
                .verify();
    }
}

