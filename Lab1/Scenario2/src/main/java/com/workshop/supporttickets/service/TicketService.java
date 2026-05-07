package com.workshop.supporttickets.service;

import com.workshop.supporttickets.data.TicketDataStore;
import com.workshop.supporttickets.model.Ticket;
import com.workshop.supporttickets.search.TicketSearchCriteria;
import com.workshop.supporttickets.search.TicketSearchEngine;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketService {

    private final TicketDataStore dataStore;
    private final TicketSearchEngine searchEngine;

    public TicketService(TicketDataStore dataStore, TicketSearchEngine searchEngine) {
        this.dataStore = dataStore;
        this.searchEngine = searchEngine;
    }

    public List<Ticket> search(TicketSearchCriteria criteria) {
        return searchEngine.search(dataStore.getAllTickets(), criteria);
    }
}
