package com.aiintelligence.radar.domain.model;

import java.time.OffsetDateTime;
import java.util.Objects;

public class News {

    private final Long id;
    private final String title;
    private final String summary;
    private final String url;
    private final SourcePlatform sourcePlatform;
    private final OffsetDateTime publishedAt;
    private final OffsetDateTime createdAt;

    public News(
            Long id,
            String title,
            String summary,
            String url,
            SourcePlatform sourcePlatform,
            OffsetDateTime publishedAt,
            OffsetDateTime createdAt
    ) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("News title cannot be blank");
        }
        if (url == null || url.isBlank()) {
            throw new IllegalArgumentException("News url cannot be blank");
        }
        if (sourcePlatform == null) {
            throw new IllegalArgumentException("Source platform cannot be null");
        }
        this.id = id;
        this.title = title;
        this.summary = summary;
        this.url = url;
        this.sourcePlatform = sourcePlatform;
        this.publishedAt = publishedAt;
        this.createdAt = createdAt == null ? OffsetDateTime.now() : createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getSummary() {
        return summary;
    }

    public String getUrl() {
        return url;
    }

    public SourcePlatform getSourcePlatform() {
        return sourcePlatform;
    }

    public OffsetDateTime getPublishedAt() {
        return publishedAt;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof News news)) {
            return false;
        }
        return Objects.equals(url, news.url);
    }

    @Override
    public int hashCode() {
        return Objects.hash(url);
    }
}
