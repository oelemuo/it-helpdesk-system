package com.helpdesk;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record AssignTicketRequest(@NotNull @Positive Integer userId
) {}
/*
* @Positive ensures the ID is greater than zero
* Integer instead of int allows us to detect missing values using @NotNull
* */
