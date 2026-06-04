package com.aiintelligence.radar.application.port.out;

import com.aiintelligence.radar.domain.model.News;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;

public interface NewsRepositoryPort {
    boolean existsByUrl(String url);

    News save(News news);

    Page<News> findAll(Pageable pageable);

    List<News> findByPublishedDate(LocalDate date);
}
