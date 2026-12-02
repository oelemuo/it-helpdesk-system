package com.helpdesk;

public record UpdateTicketRequest (
        // only attributes we allow user to modify
        Status status,
        Priority priority
) {}
