import java.util.ArrayList;
import java.util.List;

public class InMemoryTicketRepository implements TicketRepository {

    private final List<Ticket> tickets = new ArrayList<>();

    @Override
    public void save(Ticket ticket) {
        tickets.add(ticket);
    }

    @Override
    public List<Ticket> findAll(){
        return new ArrayList<>(tickets);
    }

    @Override
    public Ticket findById(int id) {
        for (Ticket ticket : tickets){
            if (ticket.getId() == id){
                return ticket;
            }
        }
        return null;
    }
    @Override
    public boolean deleteById(int id){
        Ticket ticket = findById(id);

        if (ticket == null){
            return false;
        }

        return tickets.remove(ticket);
    }
}
