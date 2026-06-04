package com.aiintelligence.radar.application.port.out;

import com.aiintelligence.radar.domain.model.News;

import java.util.List;

public interface RssProviderPort {
    List<News> fetchAll();
}
