package com.flightapp.webflux.service.impl;

import com.flightapp.webflux.entity.Ticket;
import com.flightapp.webflux.exception.ResourceNotFoundException;
import com.flightapp.webflux.repository.TicketRepository;
import com.flightapp.webflux.service.TicketService;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class TicketServiceImpl implements TicketService {

    private final TicketRepository ticketRepo;

    public TicketServiceImpl(TicketRepository ticketRepo) {
        this.ticketRepo = ticketRepo;
    }

    @Override
    public Mono<Ticket> createTicket(Ticket ticket) {
        if (ticket.getPnr() == null || ticket.getPnr().isBlank()) {
            ticket.setPnr(generatePnr());
        }
        if (ticket.getBookingDateTime() == null) {
            ticket.setBookingDateTime(LocalDateTime.now());
        }
        return ticketRepo.save(ticket);
    }

    @Override
    public Mono<Ticket> getTicketById(Long id) {
        return ticketRepo.findById(id)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Ticket not found")));
    }

    @Override
    public Mono<Void> deleteTicket(Long id) {
        return ticketRepo.findById(id)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Ticket not found")))
                .flatMap(t -> ticketRepo.deleteById(id));
    }

    @Override
    public Mono<Ticket> findByPnr(String pnr) {
        return ticketRepo.findByPnr(pnr)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Ticket not found by PNR")));
    }

    @Override
    public Flux<Ticket> findByFlightId(Long flightId) {
        return ticketRepo.findAllByFlightId(flightId);
    }

    @Override
    public Flux<Ticket> listAll() {
        return ticketRepo.findAll();
    }

    // simple PNR generator
    private String generatePnr() {
        return "PNR-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
