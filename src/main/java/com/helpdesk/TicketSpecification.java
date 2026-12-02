package com.helpdesk;

import org.springframework.data.jpa.domain.Specification;

public class TicketSpecification {

    public static Specification<Ticket> hasPriority(
            Priority priority) {

        return (root, query, cb) ->
                cb.equal(root.get("priority"), priority);
    }

    public static Specification<Ticket> hasStatus(
            Status status) {

        return (root, query, cb) ->
                cb.equal(root.get("status"), status);
    }

    public static Specification<Ticket> hasKeyword(
            String keyword) {

        return (root, query, cb) -> cb.or(
                cb.like(
                        cb.lower(root.get("title")),
                        "%" + keyword.toLowerCase() + "%"
                ),
                cb.like(
                        cb.lower(root.get("description")),
                        "%" + keyword.toLowerCase() + "%"
                )
        );
    }
}