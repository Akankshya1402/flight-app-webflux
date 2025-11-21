package com.flightapp.webflux.repository;

import com.flightapp.webflux.entity.Airline;
import com.flightapp.webflux.entity.Flight;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.r2dbc.DataR2dbcTest;

import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

import java.time.LocalDate;
import java.time.LocalDateTime;

@DataR2dbcTest
class FlightRepositoryTest {

    @Autowired
    private AirlineRepository airlineRepository;

    @Autowired
    private FlightRepository flightRepository;

    @Test
    void testSaveAndFind() {

        // --- Save airline ---
        Airline airline = new Airline(null, "H2-Air", true);
        Airline savedAirline = airlineRepository.save(airline).block();

        // --- Use stable time range ---
        LocalDate today = LocalDate.now();
        LocalDateTime dep = today.atTime(10, 0);           // 10 AM
        LocalDateTime arr = today.atTime(12, 0);           // 12 PM

        // --- Save flight ---
        Flight savedFlight = new Flight(
                null,
                "H2-101",
                "DEL",
                "BOM",
                dep,
                arr,
                2500,
                100,
                100,
                savedAirline.getId()       // important!
        );

        flightRepository.save(savedFlight).block();

        // --- Query flights between 00:00 and 23:59:59 ---
        LocalDateTime start = today.atStartOfDay();
        LocalDateTime end = today.atTime(23, 59, 59);

        Flux<Flight> found = flightRepository
                .findByFromLocationAndToLocationAndDepartureTimeBetween(
                        "DEL", "BOM",
                        start,
                        end
                );

        StepVerifier.create(found)
                .expectNextMatches(f -> f.getFlightNumber().equals("H2-101"))
                .verifyComplete();
    }
}

