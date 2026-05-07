package com.workshop.supporttickets.controller;

import com.workshop.supporttickets.model.Ticket;
import com.workshop.supporttickets.search.TicketSearchCriteria;
import com.workshop.supporttickets.service.TicketService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @GetMapping
    public List<Ticket> search(TicketSearchCriteria criteria) {
        return ticketService.search(criteria);
    }
}
