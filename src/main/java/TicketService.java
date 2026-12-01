import java.util.List;

public class TicketService {

    private final TicketRepository repository;
    private int nextId = 1;

    public TicketService(TicketRepository repository) {
        this.repository = repository;
    }

    public Ticket createTicket(String title,
                               String description,
                               Priority priority) {

        Ticket ticket = new Ticket(
                nextId++, title, description, priority
        );

        repository.save(ticket);

        return ticket;
    }

    public List<Ticket> getAllTickets() {
        return repository.findAll();
    }

    public Ticket findTicketById(int id) {
        return repository.findById(id);
    }

    public boolean updateTicket(int id, Status status,
                                Priority priority) {

        Ticket ticket = repository.findById(id);

        if (ticket == null) {
            return false;
        }

        ticket.setStatus(status);
        ticket.setPriority(priority);

        return true;
    }

    public boolean deleteTicket(int id) {
        return repository.deleteById(id);
    }
}