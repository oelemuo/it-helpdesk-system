package com.helpdesk;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface JpaTicketRepository
        extends JpaRepository<Ticket, Integer>,
        JpaSpecificationExecutor<Ticket> {

    List<Ticket> findByPriority(Priority priority);
    List<Ticket> findByStatus(Status status);

    List<Ticket> findByPriorityAndStatus(Priority priority, Status status);

    Page<Ticket> findByPriority(
            Priority priority, Pageable pageable
    );
    Page<Ticket> findByStatus(
            Status status, Pageable pageable
    );
    Page<Ticket> findByPriorityAndStatus(
            Priority priority, Status status, Pageable pageable
    );

    List<Ticket> status(Status status);

    @Query("""
    SELECT t FROM Ticket t
    WHERE LOWER(t.title) LIKE LOWER(CONCAT('%', :keyword, '%'))
    OR LOWER(t.description) LIKE LOWER(CONCAT('%', :keyword, '%'))
    """)
    Page<Ticket> searchByKeyword(
            @Param("keyword") String keyword,
            Pageable pageable);
    /*
     * extends - allows interface to inherit another interface
     * Ticket - The entity this repository
     * Integer - The data type of its primary key
     * JpaRepository - Provides built-in database operation
     * */

    List<Ticket> findByAssignedUser_Id(int userId);
    // The underscore tells Spring Data JPA to navigate the relationship between Ticket and user
}
