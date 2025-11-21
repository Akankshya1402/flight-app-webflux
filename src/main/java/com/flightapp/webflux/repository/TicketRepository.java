package com.flightapp.webflux.repository;

import com.flightapp.webflux.entity.Ticket;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface TicketRepository extends R2dbcRepository<Ticket, Long> {

    Mono<Ticket> findByPnr(String pnr);

    Flux<Ticket> findAllByFlightId(Long flightId);
}

