package com.aiintelligence.radar.domain.policy;

import com.aiintelligence.radar.application.port.out.NewsRepositoryPort;
import com.aiintelligence.radar.domain.model.News;
import org.springframework.stereotype.Component;

@Component
public class UniqueUrlNewsSavePolicy implements NewsSavePolicy {

    private final NewsRepositoryPort newsRepositoryPort;

    public UniqueUrlNewsSavePolicy(NewsRepositoryPort newsRepositoryPort) {
        this.newsRepositoryPort = newsRepositoryPort;
    }

    @Override
    public boolean shouldSave(News news) {
        return !newsRepositoryPort.existsByUrl(news.getUrl());
    }
}
