package com.flightapp.webflux.service.impl;

import com.flightapp.webflux.entity.Ticket;
import com.flightapp.webflux.exception.ResourceNotFoundException;
import com.flightapp.webflux.repository.TicketRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class TicketServiceImplTest {

    private TicketRepository ticketRepo;
    private TicketServiceImpl service;

    @BeforeEach
    void setup() {
        ticketRepo = Mockito.mock(TicketRepository.class);
        service = new TicketServiceImpl(ticketRepo);
    }

    @Test
    void createTicket_shouldSave() {
        Ticket t = new Ticket(null, "PNR-XYZ", 1L, "John", "j@e.com", "M", 30, LocalDateTime.now(), "1A", 3000.0);
        when(ticketRepo.save(any(Ticket.class))).thenReturn(Mono.just(new Ticket(1L, t.getPnr(), t.getFlightId(), t.getPassengerName(), t.getPassengerEmail(), t.getGender(), t.getAge(), t.getBookingDateTime(), t.getSeatNo(), t.getPrice())));

        StepVerifier.create(service.createTicket(t))
                .expectNextMatches(saved -> saved.getId() != null && saved.getPnr().equals("PNR-XYZ"))
                .verifyComplete();
    }

    @Test
    void getTicketById_notFound_shouldError() {
        when(ticketRepo.findById(99L)).thenReturn(Mono.empty());
        StepVerifier.create(service.getTicketById(99L))
                .expectError(ResourceNotFoundException.class)
                .verify();
    }
}

