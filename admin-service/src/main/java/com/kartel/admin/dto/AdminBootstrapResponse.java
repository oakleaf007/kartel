package com.kartel.admin.dto;

import java.time.Instant;
import java.util.UUID;

public record AdminBootstrapResponse(
    UUID id,
    String username,
    String email,
    Instant createdAt
) {}