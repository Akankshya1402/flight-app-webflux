package com.flightapp.webflux.controller;

import com.flightapp.webflux.dto.FlightSearchRequest;
import com.flightapp.webflux.entity.Airline;
import com.flightapp.webflux.entity.Flight;
import com.flightapp.webflux.service.FlightService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.reactive.server.WebTestClient;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@WebFluxTest(FlightController.class)
class FlightControllerTest {

    @Autowired
    private WebTestClient client;

    @MockBean
    private FlightService flightService;

    @Test
    void testSearchFlights() {

        Flight flight = new Flight(
                1L, "AI-203", "DEL", "BOM",
                LocalDateTime.now(),
                LocalDateTime.now().plusHours(2),
                5000, 180, 150, 1L
        );

        when(flightService.searchFlights(any()))
                .thenReturn(Flux.just(flight));

        FlightSearchRequest req = new FlightSearchRequest();
        req.setFromLocation("DEL");
        req.setToLocation("BOM");
        req.setDate(LocalDate.now());

        client.post()
                .uri("/api/v1.0/flight/search")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(req)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$[0].flightNumber").isEqualTo("AI-203");
    }

    @Test
    void testAddAirline() {
        Airline a = new Airline(1L, "IndiGo", true);

        when(flightService.addAirline(any()))
                .thenReturn(Mono.just(a));

        client.post()
                .uri("/api/v1.0/flight/airline/add")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue("{\"airlineName\": \"IndiGo\", \"active\": true}")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.airlineName").isEqualTo("IndiGo");
    }

    @Test
    void testAddFlight() {

        Flight f = new Flight(
                1L, "AI-111", "DEL", "HYD",
                LocalDateTime.now(),
                LocalDateTime.now().plusHours(2),
                3500, 200, 150, 1L
        );

        when(flightService.addFlight(any()))
                .thenReturn(Mono.just(f));

        client.post()
                .uri("/api/v1.0/flight/airline/inventory/add")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue("""
                    {
                      "flightNumber": "AI-111",
                      "fromLocation": "DEL",
                      "toLocation": "HYD",
                      "price": 3500,
                      "totalSeats": 200,
                      "availableSeats": 150,
                      "airlineId": 1
                    }
                """)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.flightNumber").isEqualTo("AI-111");
    }
}

