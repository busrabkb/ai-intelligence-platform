package com.aiintelligence.radar.adapter.out.persistence;

import com.aiintelligence.radar.application.port.out.NewsRepositoryPort;
import com.aiintelligence.radar.domain.model.News;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;

@Component
public class NewsPersistenceAdapter implements NewsRepositoryPort {

    private final SpringDataNewsRepository repository;

    public NewsPersistenceAdapter(SpringDataNewsRepository repository) {
        this.repository = repository;
    }

    @Override
    public boolean existsByUrl(String url) {
        return repository.existsByUrl(url);
    }

    @Override
    public News save(News news) {
        NewsJpaEntity entity = toEntity(news);
        NewsJpaEntity saved = repository.save(entity);
        return toDomain(saved);
    }

    @Override
    public Page<News> findAll(Pageable pageable) {
        return repository.findAll(pageable).map(this::toDomain);
    }

    @Override
    public List<News> findByPublishedDate(LocalDate date) {
        OffsetDateTime from = date.atStartOfDay().atOffset(ZoneOffset.UTC);
        OffsetDateTime to = from.plusDays(1);
        return repository.findByPublishedAtBetweenOrderByPublishedAtDesc(from, to)
                .stream()
                .map(this::toDomain)
                .toList();
    }

    private NewsJpaEntity toEntity(News news) {
        NewsJpaEntity entity = new NewsJpaEntity();
        entity.setId(news.getId());
        entity.setTitle(news.getTitle());
        entity.setSummary(news.getSummary());
        entity.setUrl(news.getUrl());
        entity.setSourcePlatform(news.getSourcePlatform());
        entity.setPublishedAt(news.getPublishedAt());
        entity.setCreatedAt(news.getCreatedAt());
        return entity;
    }

    private News toDomain(NewsJpaEntity entity) {
        return new News(
                entity.getId(),
                entity.getTitle(),
                entity.getSummary(),
                entity.getUrl(),
                entity.getSourcePlatform(),
                entity.getPublishedAt(),
                entity.getCreatedAt()
        );
    }
}
