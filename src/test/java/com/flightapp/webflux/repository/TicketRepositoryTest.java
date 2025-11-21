package com.flightapp.webflux.repository;

import com.flightapp.webflux.config.TestDbConfig;
import com.flightapp.webflux.entity.Ticket;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.r2dbc.DataR2dbcTest;
import org.springframework.context.annotation.Import;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.time.LocalDateTime;

@DataR2dbcTest
@Import(TestDbConfig.class)
class TicketRepositoryTest {

    @Autowired
    private TicketRepository ticketRepository;

    @Test
    void saveAndFindByPnr() {

        Ticket t = new Ticket(
                null,                   // id
                "PNR123",               // pnr
                1L,                     // flightId
                "Akankshya",            // passengerName
                "akankshya@gmail.com",  // passengerEmail
                "F",                    // gender
                24,                     // age
                LocalDateTime.now(),    // bookingDateTime
                "12A",                  // seatNo
                2500.0                  // price
        );

        Mono<Ticket> saved = ticketRepository.save(t)
                .flatMap(savedTicket ->
                        ticketRepository.findByPnr(savedTicket.getPnr())
                );

        StepVerifier.create(saved)
                .expectNextMatches(ticket ->
                        ticket.getPnr().equals("PNR123") &&
                        ticket.getPassengerName().equals("Akankshya") &&
                        ticket.getSeatNo().equals("12A")
                )
                .verifyComplete();
    }
}





