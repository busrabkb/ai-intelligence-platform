package com.aiintelligence.radar.application.port.in;

import com.aiintelligence.radar.domain.model.News;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;

public interface GetNewsQuery {
    Page<News> getAll(Pageable pageable);

    List<News> getByDate(LocalDate date);
}
