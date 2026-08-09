package com.scaleitup.systemdesign.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.UUID;

public record TopicResponse(
        UUID id,
        String title,
        String description,
        String category,
        String content,
        Instant createdAt
) implements Serializable {}
