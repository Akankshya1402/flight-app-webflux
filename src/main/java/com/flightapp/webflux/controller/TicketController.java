package com.flightapp.webflux.controller;

import com.flightapp.webflux.entity.Ticket;
import com.flightapp.webflux.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1.0/ticket")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    // Create ticket
    @PostMapping("/add")
    public Mono<Ticket> addTicket(@Valid @RequestBody Ticket ticket) {
        return ticketService.createTicket(ticket);
    }

    // Get by id
    @GetMapping("/{id}")
    public Mono<Ticket> getTicket(@PathVariable Long id) {
        return ticketService.getTicketById(id);
    }

    // Delete
    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> deleteTicket(@PathVariable Long id) {
        return ticketService.deleteTicket(id)
                .thenReturn(ResponseEntity.noContent().<Void>build());
    }

    // Find by PNR
    @GetMapping("/pnr/{pnr}")
    public Mono<Ticket> getByPnr(@PathVariable String pnr) {
        return ticketService.findByPnr(pnr);
    }

    // Tickets by flight
    @GetMapping("/flight/{flightId}")
    public Flux<Ticket> ticketsByFlight(@PathVariable Long flightId) {
        return ticketService.findByFlightId(flightId);
    }

    // List all tickets
    @GetMapping("/all")
    public Flux<Ticket> allTickets() {
        return ticketService.listAll();
    }
}

