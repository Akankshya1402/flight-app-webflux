package com.flightapp.webflux.service;

import com.flightapp.webflux.entity.Ticket;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface TicketService {

    Mono<Ticket> createTicket(Ticket ticket);

    Mono<Ticket> getTicketById(Long id);

    Mono<Void> deleteTicket(Long id);

    Mono<Ticket> findByPnr(String pnr);

    Flux<Ticket> findByFlightId(Long flightId);

    Flux<Ticket> listAll();
}
