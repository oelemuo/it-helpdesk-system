package com.helpdesk;
import org.apache.coyote.Response;
import org.springframework.boot.autoconfigure.batch.BatchTransactionManager;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.service.annotation.DeleteExchange;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {
    private final TicketService ticketService;

    // constructor
    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @GetMapping
    public List<Ticket> getAllTickets(){
        return ticketService.getAllTickets();
    }
    @PostMapping // Handles HTTP POST request
    public ResponseEntity<Ticket> createTicket(
            @Valid @RequestBody CreateTicketRequest request) {
        Ticket ticket = ticketService.createTicket(
                request.title(),
                request.description(),
                request.priority()
        );

        return ResponseEntity.status(201).body(ticket);
    }


    // Path variable extracts the value from the URL // ResponseEntity allows us to control HTTP status code and response bodies
    @GetMapping("/{id}")
    public ResponseEntity<Ticket> getTicketById(@PathVariable int id){

        Ticket ticket = ticketService.findTicketById(id);

        if (ticket == null){
            return ResponseEntity.notFound().build(); // returns HTTP 404
        }

        return ResponseEntity.ok(ticket); // ok(ticket) returns HTTP 200 alongside the ticket data
    }

    //
    @PutMapping("/{id}")
    public ResponseEntity<Ticket> updateTicket(
            @PathVariable int id,
            @RequestBody UpdateTicketRequest request) {
        boolean updated = ticketService.updateTicket(
                id,
                request.status(),
                request.priority()
        );

        if(!updated){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                ticketService.findTicketById(id)
        );
    }
    /*
    * Understand the code:
    * @PutMapping handles HTTP PUT request
    * @PathVariable identifies which ticket to update
    * @RequestBody supplies the updated information
    * !update means the update was unsuccessful
    * */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTicket(@PathVariable int id){

        boolean deleted = ticketService.deleteTicket(id);

        if(!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();

    }
    /*
    * @DeleteMapping - Handle HTTP Delete request
    * ResponseEntity<Void> - Returns HTTP 204 indicating successful execution without returning data
    * noContent() - Returns HTTP 204, indicating successful execution without returning data
    *
    * */
    @GetMapping("/priority/{priority}")
    public List<Ticket> getTicketByPriority(
            @PathVariable Priority priority) {
        return ticketService.getTicketsByPriority(priority);
    }

    @GetMapping("/status{status}")
    public List<Ticket> getTicketByStatus(
            @PathVariable Status status) {
        return ticketService.getTicketsByStatus(status);
    }

    @GetMapping("/filter")
    public List<Ticket> filterTickets(
            @RequestParam(required = false) Priority priority,
            @RequestParam (required = false) Status status) {

        return ticketService.filterTickets(priority, status);
    }
    @GetMapping("/paginated")
    public Page<Ticket> getPaginatedTickets(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "3") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction){

        if(page < 0 || size < 1 || size > 100
                || !List.of("id","title").contains(sortBy)
                || !List.of("asc", "desc").contains(direction)){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid pagination of sorting parameters"
            );

        }

        Sort sort = Sort.by(
                Sort.Direction.fromString(direction), sortBy
        );


        return ticketService.getPaginatedTickets(
                PageRequest.of(page, size, sort)
        );
    }

    @GetMapping("/search")
    public Page<Ticket> searchTickets(
            @RequestParam(required = false) Priority priority,
            @RequestParam(required = false) Status status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "3") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction){

        if(page < 0 || size < 1 || size > 100
        || !List.of("id", "title").contains(sortBy)
        || !List.of("asc", "desc").contains(direction)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid pagination of sorting Parameters");
        }

        Sort sort = Sort.by(
                Sort.Direction.fromString(direction), sortBy);
        return ticketService.searchTickets(
                priority,
                status,
                PageRequest.of(page, size, sort));
    }
    @GetMapping("/keyword")
    public Page<Ticket> searchByKeyword(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "3") int size) {

        if (page < 0 || size < 1 || size > 100) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid pagination parameters");
        }

        return ticketService.searchByKeyword(
                keyword,
                PageRequest.of(page, size, Sort.by("id"))
        );
    }

    @GetMapping("/dynamic-search")
    public Page<Ticket> dynamicSearch(
            @RequestParam(required = false) Priority priority,
            @RequestParam(required = false) Status status,
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "3") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(required = false) String direction) {

        if (page < 0 || size < 1 || size > 100
        || !List.of("id", "title").contains(sortBy)
        || !List.of("asc", "desc").contains(direction)) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid pagination or sorting parameters");
        }
        Sort sort = Sort.by(
                Sort.Direction.fromString(direction), sortBy);


        return ticketService.dynamicSearch(
                priority, status, keyword, PageRequest.of(page, size, sort));
    }
    @PatchMapping("/{id}/assign")
    public ResponseEntity<Ticket> assignTicket(
            @PathVariable int id,
            @Valid @RequestBody AssignTicketRequest request) {
        Ticket ticket = ticketService.assignTicket(
                id, request.userId()
        );

        return ResponseEntity.ok(ticket);
    }
    // get tickets by user
    @GetMapping("/assigned/{userId}")
    public ResponseEntity<List<Ticket>> getAssignedTickets(
            @PathVariable int userId) {
        // returning tickets
        List<Ticket> tickets = ticketService.getAssignedTickets(userId);

        return ResponseEntity.ok(tickets);
    }
    /*
    * New Method -> PATCH: A HTTP method used to partially update a resource. Only thing to be updated is the Assigned user.
    * */

    @PatchMapping("/{id}/unassign")
    public ResponseEntity<Ticket> unassignTicket(
            @PathVariable int id) {

        Ticket ticket = ticketService.unassignedTicket(id);

        return ResponseEntity.ok(ticket);
    }


}
