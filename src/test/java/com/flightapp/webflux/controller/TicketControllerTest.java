package com.flightapp.webflux.controller;

import com.flightapp.webflux.entity.Ticket;
import com.flightapp.webflux.service.TicketService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@WebFluxTest(controllers = TicketController.class)
class TicketControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @MockBean
    private TicketService ticketService;

    @Test
    void addTicket_returnsCreatedTicket() {
        Ticket t = new Ticket(1L, "PNR-111", 1L, "Alice", "a@e.com", "F", 26, LocalDateTime.now(), "12A", 3500);
        when(ticketService.createTicket(any())).thenReturn(Mono.just(t));

        webTestClient.post()
                .uri("/api/v1.0/ticket/add")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue("{\"flightId\":1, \"passengerName\":\"Alice\",\"passengerEmail\":\"a@e.com\",\"seatNo\":\"12A\",\"price\":3500}")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.pnr").isNotEmpty()
                .jsonPath("$.passengerName").isEqualTo("Alice");
    }
}
