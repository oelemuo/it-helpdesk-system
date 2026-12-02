package com.helpdesk;
import org.apache.coyote.Response;
import org.springframework.boot.reactor.ReactorEnvironmentPostProcessor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;


@Service
public class TicketService {

    private final JpaTicketRepository repository;
    private final UserRepository userRepository;

    public TicketService(JpaTicketRepository  repository, UserRepository userRepository) {
        this.repository = repository;
        this.userRepository = userRepository;
    }

    public Ticket createTicket(String title,
                               String description,
                               Priority priority) {

        Ticket ticket = new Ticket(title, description, priority);

        return repository.save(ticket);

    }

    public List<Ticket> getAllTickets() {
        return repository.findAll();
    }

    public Ticket findTicketById(int id) {
        return repository.findById(id).orElse(null);
    }

    public boolean updateTicket(int id, Status status,
                                Priority priority) {

        Ticket ticket = findTicketById(id);

        if (ticket == null) {
            return false;
        }

        ticket.setStatus(status);
        ticket.setPriority(priority);

        repository.save(ticket);

        return true;
    }

    public boolean deleteTicket(int id) {
        if (!repository.existsById(id)){
            return false;
        }

        repository.deleteById(id);

        return true;
    }
    // List for filters
    public List<Ticket> getTicketsByPriority(Priority priority){
        return repository.findByPriority(priority);
    }

    public List<Ticket> getTicketsByStatus(Status status) {
        return repository.findByStatus(status);
    }
    // simplify filter
    public List<Ticket> filterTickets(
            Priority priority, Status status){

        if(priority != null && status != null) {
            return repository.findByPriorityAndStatus(priority, status);
        }

        if(priority != null) {
            return repository.findByPriority(priority);
        }

        if(status != null) {
            return repository.findByStatus(status);
        }

        return repository.findAll();
    }

    public Page<Ticket> getPaginatedTickets(Pageable pageable){
        return repository.findAll(pageable);
    }

    public Page<Ticket> searchTickets (
            Priority priority, Status status, Pageable pageable) {
        if(priority != null && status != null){
            return repository.findByPriorityAndStatus(
                    priority, status, pageable);
        }

        if (priority != null){
            return repository.findByPriority(priority, pageable);
        }
        if (status != null){
            return repository.findByStatus(status, pageable);
        }
        return repository.findAll(pageable);
    }
    public Page<Ticket> searchByKeyword(
            String keyword, Pageable pageable) {

        return repository.searchByKeyword(keyword, pageable);
    }

    public Page<Ticket> dynamicSearch(
            Priority priority,
            Status status,
            String keyword,
            Pageable pageable) {

        Specification<Ticket> spec =
                (root, query, cb) -> cb.conjunction();

        if (priority != null) {
            spec = spec.and(
                    TicketSpecification.hasPriority(priority));
        }

        if (status != null) {
            spec = spec.and(
                    TicketSpecification.hasStatus(status));
        }

        if (keyword != null && !keyword.isBlank()) {
            spec = spec.and(
                    TicketSpecification.hasKeyword(keyword));
        }

        return repository.findAll(spec, pageable);
    }
    /*
    * cb.conjunction() - initial condition is always true
    * spec.and() - combines an existing speciifcation with another condition
    * isBlank() - checks whether a string is empty or contains white space
    * findAll - Executes the dynamically constructed querry
    * */

    public Ticket assignTicket(int ticketId, int userId){
        Ticket ticket = repository.findById(ticketId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Ticket not found"));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Ticket not found"));
        if(user.getRole() != Role.TECHNICIAN) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Only technicians can be assigned tickets");
        }

        ticket.setAssignedUser(user);
        return repository.save(ticket);
    }
    /**
     * orElseThrow() - Throws an exception when an Optional is empty
     * Business Rules - Restrict operations based on applications requirements
     * Foreign Keys
     * Dependency Injection
     */

    public List<Ticket> getAssignedTickets(int userId){

        if(!userRepository.existsById(userId)){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "USer not found"
            );
        }
        return repository.findByAssignedUser_Id(userId);
    }
    // verifying the user exists before retrieving ticket

    @Transactional
    public Ticket unassignedTicket(int ticketId){

        Ticket ticket = repository.findById(ticketId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Ticket not found"
        ));

        ticket.setAssignedUser(null);

        return ticket;
    }
    /*
    * Transactional allows Hibernate to track changes to manage entities and automatically persist (dirty checking)
    * */


}
