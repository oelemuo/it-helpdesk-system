import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

import java.util.Locale;


public class TicketServiceTest {

    private TicketService service;
    // automatically executes before every test, each test starts with a fresh repository
    @BeforeEach
    public void setUp(){
        TicketRepository repository = new InMemoryTicketRepository();
        service = new TicketService(repository);
    }

    @Test
    public void testUpdateTicket(){
        Ticket ticket = service.createTicket(
                "Network Issue",
                "Connection failed",
                Priority.LOW
        );

        boolean updated = service.updateTicket(
                ticket.getId(),
                Status.RESOLVED,
                Priority.HIGH
        );

        assertTrue(updated);
        assertEquals(Status.RESOLVED, ticket.getStatus());
        assertEquals(Priority.HIGH, ticket.getPriority());
    }

    @Test
    public void testDeleteTicket() {
        Ticket ticket = service.createTicket(
                "Printer issues",
                "Printer Offline",
                Priority.LOW
        );

        boolean deleted = service.deleteTicket(ticket.getId());

        assertTrue(deleted);
        assertNull(service.findTicketById(ticket.getId()));
        assertEquals(0, service.getAllTickets().size());
    }
    @Test
    public void testUpdateNonexistentTicket(){
        boolean updated = service.updateTicket(
                999,
                Status.RESOLVED,
                Priority.HIGH
        );

        assertFalse(updated);
    }

    @Test
    public void testDeleteNonexistentTicket(){
        boolean deleted = service.deleteTicket(999);
        assertFalse(deleted);
    }



    @Test
    public void testCreateTicket() {
        Ticket ticket = service.createTicket(
                "Network Issue",
                "Unable to connect",
                Priority.HIGH
        );

        assertEquals(1, ticket.getId());
        assertEquals("Network Issue", ticket.getTitle());
        assertEquals(Priority.HIGH, ticket.getPriority());
        assertEquals(Status.OPEN, ticket.getStatus());
        assertEquals(1, service.getAllTickets().size());

    }
}
