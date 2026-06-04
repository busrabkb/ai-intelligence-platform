package com.aiintelligence.radar.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.OffsetDateTime;
import java.time.LocalDate;
import java.util.List;

public interface SpringDataNewsRepository extends JpaRepository<NewsJpaEntity, Long> {

    boolean existsByUrl(String url);

    List<NewsJpaEntity> findByPublishedAtBetweenOrderByPublishedAtDesc(OffsetDateTime from, OffsetDateTime to);
}
