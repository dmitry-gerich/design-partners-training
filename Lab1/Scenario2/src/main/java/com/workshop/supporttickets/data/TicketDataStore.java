package com.workshop.supporttickets.data;

import com.workshop.supporttickets.model.Priority;
import com.workshop.supporttickets.model.Ticket;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class TicketDataStore {

    private final List<Ticket> tickets;

    public TicketDataStore() {
        this.tickets = List.of(
                new Ticket("TK-001", "Login page crashes on Safari",
                        "Users report blank screen after entering credentials on Safari 17",
                        "open", Priority.CRITICAL, "alice",
                        LocalDateTime.of(2025, 3, 1, 9, 15)),
                new Ticket("TK-002", "Update user profile API docs",
                        "Swagger docs for /api/users/profile are outdated",
                        "open", Priority.LOW, "bob",
                        LocalDateTime.of(2025, 3, 5, 14, 30)),
                new Ticket("TK-003", "Dashboard widget alignment broken",
                        "Revenue chart overlaps with the activity feed on narrow viewports",
                        "in_progress", Priority.MEDIUM, "charlie",
                        LocalDateTime.of(2025, 2, 20, 11, 0)),
                new Ticket("TK-004", "Email notifications delayed",
                        "Alert emails arriving 10+ minutes late since last deployment",
                        "open", Priority.HIGH, "alice",
                        LocalDateTime.of(2025, 3, 10, 8, 45)),
                new Ticket("TK-005", "Add dark mode support",
                        "Implement dark mode toggle in user preferences",
                        "open", Priority.MEDIUM, "diana",
                        LocalDateTime.of(2025, 1, 15, 16, 20)),
                new Ticket("TK-006", "Database connection pool exhaustion",
                        "Production sees intermittent connection timeouts under load",
                        "resolved", Priority.CRITICAL, "bob",
                        LocalDateTime.of(2025, 2, 28, 7, 30)),
                new Ticket("TK-007", "Improve search performance",
                        "Full-text search takes over 3 seconds on large datasets",
                        "in_progress", Priority.HIGH, "charlie",
                        LocalDateTime.of(2025, 3, 8, 13, 0)),
                new Ticket("TK-008", "Fix CSV export encoding",
                        "Exported CSV files have garbled characters for non-ASCII names",
                        "resolved", Priority.LOW, "diana",
                        LocalDateTime.of(2025, 3, 12, 10, 15))
        );
    }

    public List<Ticket> getAllTickets() {
        return tickets;
    }
}
