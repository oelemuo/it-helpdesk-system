import java.util.List;

public interface TicketRepository {

    void save(Ticket ticket);
    List<Ticket> findAll();
    Ticket findById (int id);
    boolean deleteById(int id);

}
