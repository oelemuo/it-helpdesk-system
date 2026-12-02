package com.helpdesk;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
public record CreateTicketRequest(
        @NotBlank String title,
        @NotBlank String description,
        @NotNull Priority priority
) {}