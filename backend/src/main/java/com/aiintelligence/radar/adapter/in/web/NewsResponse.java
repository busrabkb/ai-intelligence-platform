package com.aiintelligence.radar.adapter.in.web;

import com.aiintelligence.radar.domain.model.News;

import java.time.OffsetDateTime;

public record NewsResponse(
        Long id,
        String title,
        String summary,
        String url,
        String sourcePlatform,
        OffsetDateTime publishedAt
) {
    public static NewsResponse from(News news) {
        return new NewsResponse(
                news.getId(),
                news.getTitle(),
                news.getSummary(),
                news.getUrl(),
                news.getSourcePlatform().name(),
                news.getPublishedAt()
        );
    }
}
