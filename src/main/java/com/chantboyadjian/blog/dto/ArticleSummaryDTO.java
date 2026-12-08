package com.chantboyadjian.blog.dto;

import java.time.Instant;
import java.util.UUID;

public record ArticleSummaryDTO(
        UUID id,
        String slug,
        String title,
        String summary,
        String topic,
        Instant publishedAt,
        String coverImage,
        String coverAlt) {
}
