package com.workshop.supporttickets.search;

import com.workshop.supporttickets.model.Priority;
import com.workshop.supporttickets.model.Ticket;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TicketSearchEngineTest {

    private TicketSearchEngine engine;
    private List<Ticket> tickets;

    @BeforeEach
    void setUp() {
        engine = new TicketSearchEngine();
        tickets = List.of(
                new Ticket("TK-001", "Login bug", "Safari crash",
                        "open", Priority.CRITICAL, "alice",
                        LocalDateTime.of(2025, 3, 1, 9, 0)),
                new Ticket("TK-002", "Update docs", "Outdated API docs",
                        "open", Priority.LOW, "charlie",
                        LocalDateTime.of(2025, 3, 5, 14, 0)),
                new Ticket("TK-003", "Dashboard fix", "Widget alignment",
                        "in_progress", Priority.MEDIUM, "bob",
                        LocalDateTime.of(2025, 2, 20, 11, 0)),
                new Ticket("TK-004", "Email delay", "Notifications late",
                        "open", Priority.HIGH, "alice",
                        LocalDateTime.of(2025, 3, 10, 8, 0))
        );
    }

    @Nested
    class Filtering {

        @Test
        void noFiltersReturnsAll() {
            var criteria = new TicketSearchCriteria();
            var results = engine.search(tickets, criteria);
            assertThat(results).hasSize(4);
        }

        @Test
        void queryMatchesTitle() {
            var criteria = new TicketSearchCriteria();
            criteria.setQuery("login");
            var results = engine.search(tickets, criteria);
            assertThat(results).hasSize(1);
            assertThat(results.getFirst().getId()).isEqualTo("TK-001");
        }

        @Test
        void queryMatchesDescription() {
            var criteria = new TicketSearchCriteria();
            criteria.setQuery("alignment");
            var results = engine.search(tickets, criteria);
            assertThat(results).hasSize(1);
            assertThat(results.getFirst().getId()).isEqualTo("TK-003");
        }

        @Test
        void queryIsCaseInsensitive() {
            var criteria = new TicketSearchCriteria();
            criteria.setQuery("SAFARI");
            var results = engine.search(tickets, criteria);
            assertThat(results).hasSize(1);
            assertThat(results.getFirst().getId()).isEqualTo("TK-001");
        }

        @Test
        void statusFilters() {
            var criteria = new TicketSearchCriteria();
            criteria.setStatus("open");
            var results = engine.search(tickets, criteria);
            assertThat(results).hasSize(3);
            assertThat(results).allMatch(t -> t.getStatus().equals("open"));
        }

        @Test
        void queryAndStatusCombine() {
            var criteria = new TicketSearchCriteria();
            criteria.setQuery("docs");
            criteria.setStatus("open");
            var results = engine.search(tickets, criteria);
            assertThat(results).hasSize(1);
            assertThat(results.getFirst().getId()).isEqualTo("TK-002");
        }

        @Test
        void noMatchReturnsEmpty() {
            var criteria = new TicketSearchCriteria();
            criteria.setQuery("nonexistent");
            var results = engine.search(tickets, criteria);
            assertThat(results).isEmpty();
        }
    }

    @Nested
    class SortingByCreatedAt {

        @Test
        void ascending() {
            var criteria = new TicketSearchCriteria();
            criteria.setSortBy("createdAt");
            criteria.setDirection("asc");
            var results = engine.search(tickets, criteria);
            assertThat(results).extracting(Ticket::getId)
                    .containsExactly("TK-003", "TK-001", "TK-002", "TK-004");
        }

        @Test
        void descending() {
            var criteria = new TicketSearchCriteria();
            criteria.setSortBy("createdAt");
            criteria.setDirection("desc");
            var results = engine.search(tickets, criteria);
            assertThat(results).extracting(Ticket::getId)
                    .containsExactly("TK-004", "TK-002", "TK-001", "TK-003");
        }
    }

    @Nested
    class SortingByTitle {

        @Test
        void ascending() {
            var criteria = new TicketSearchCriteria();
            criteria.setSortBy("title");
            criteria.setDirection("asc");
            var results = engine.search(tickets, criteria);
            assertThat(results).extracting(Ticket::getTitle)
                    .containsExactly("Dashboard fix", "Email delay", "Login bug", "Update docs");
        }

        @Test
        void descending() {
            var criteria = new TicketSearchCriteria();
            criteria.setSortBy("title");
            criteria.setDirection("desc");
            var results = engine.search(tickets, criteria);
            assertThat(results).extracting(Ticket::getTitle)
                    .containsExactly("Update docs", "Login bug", "Email delay", "Dashboard fix");
        }
    }

    @Nested
    class SortingByPriority {

        @Test
        void ascending() {
            var criteria = new TicketSearchCriteria();
            criteria.setSortBy("priority");
            criteria.setDirection("asc");
            var results = engine.search(tickets, criteria);
            assertThat(results).extracting(Ticket::getPriority)
                    .containsExactly(Priority.LOW, Priority.MEDIUM, Priority.HIGH, Priority.CRITICAL);
        }

        @Test
        void descending() {
            var criteria = new TicketSearchCriteria();
            criteria.setSortBy("priority");
            criteria.setDirection("desc");
            var results = engine.search(tickets, criteria);
            assertThat(results).extracting(Ticket::getPriority)
                    .containsExactly(Priority.CRITICAL, Priority.HIGH, Priority.MEDIUM, Priority.LOW);
        }
    }

    @Nested
    class SortingByAssignee {

        @Test
        void ascending() {
            var criteria = new TicketSearchCriteria();
            criteria.setSortBy("assignee");
            criteria.setDirection("asc");
            var results = engine.search(tickets, criteria);
            assertThat(results).extracting(Ticket::getAssignee)
                    .containsExactly("alice", "alice", "bob", "charlie");
        }

        @Test
        void descending() {
            var criteria = new TicketSearchCriteria();
            criteria.setSortBy("assignee");
            criteria.setDirection("desc");
            var results = engine.search(tickets, criteria);
            assertThat(results).extracting(Ticket::getAssignee)
                    .containsExactly("charlie", "bob", "alice", "alice");
        }
    }

    @Nested
    class Validation {

        @Test
        void invalidSortByFieldThrows() {
            var criteria = new TicketSearchCriteria();
            criteria.setSortBy("nonexistent");
            assertThatThrownBy(() -> engine.search(tickets, criteria))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        void invalidDirectionThrows() {
            var criteria = new TicketSearchCriteria();
            criteria.setSortBy("createdAt");
            criteria.setDirection("upward");
            assertThatThrownBy(() -> engine.search(tickets, criteria))
                    .isInstanceOf(IllegalArgumentException.class);
        }
    }

    @Nested
    class SortingWithFilters {

        @Test
        void filterAndSortCombine() {
            var criteria = new TicketSearchCriteria();
            criteria.setStatus("open");
            criteria.setSortBy("createdAt");
            criteria.setDirection("asc");
            var results = engine.search(tickets, criteria);
            assertThat(results).extracting(Ticket::getId)
                    .containsExactly("TK-001", "TK-002", "TK-004");
        }
    }
}
