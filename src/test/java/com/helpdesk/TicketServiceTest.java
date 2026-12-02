package com.helpdesk;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import static org.mockito.Mockito.*;
import java.util.Optional;

import javax.crypto.spec.PSource;
import java.util.List;


public class TicketServiceTest {

    private TicketService service;
    private JpaTicketRepository repository;

    @Test
    public void testUpdateTicket(){
        Ticket ticket = new Ticket(
                "Network Issue",
                "Connection failed",
                Priority.LOW
        );

        when(repository.findById(1)).thenReturn(Optional.of(ticket));

        boolean updated = service.updateTicket(
                1,
                Status.RESOLVED,
                Priority.HIGH
        );

        assertTrue(updated);
        assertEquals(Status.RESOLVED, ticket.getStatus());
        assertEquals(Priority.HIGH, ticket.getPriority());

        verify(repository).save(ticket);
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

        when(repository.findById(999)).thenReturn(Optional.empty());

        boolean updated = service.updateTicket(
                999,
                Status.RESOLVED,
                Priority.HIGH
        );

        assertFalse(updated);
        verify(repository, never()).save(any(Ticket.class));
    }

    @Test
    public void testDeleteNonexistentTicket(){

        when(repository.existsById(999)).thenReturn(false);

        boolean deleted = service.deleteTicket(999);


        assertFalse(deleted);
        verify(repository, never()).deleteById(999);
    }



    @Test
    public void testCreateTicket() {

        when(repository.save(any(Ticket.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));


        Ticket ticket = service.createTicket(
                "Network Issue",
                "Unable to connect",
                Priority.HIGH
        );

        assertEquals("Network Issue", ticket.getTitle());
        assertEquals(Priority.HIGH, ticket.getPriority());
        assertEquals(Status.OPEN, ticket.getStatus());

        verify(repository).save(any(Ticket.class));

    }
    @Test
    public void testLambdaExpression() {
        List<String> names = List.of("John", "David", "Alex");

        names.forEach(name -> {
            System.out.println(name.toUpperCase());
        });
    }

    private UserRepository userRepository;

    @BeforeEach
    public void setUp() {
        repository = mock(JpaTicketRepository.class);
        userRepository = mock(UserRepository.class);

        service = new TicketService(repository, userRepository);
    }
}
/*
*
* */
