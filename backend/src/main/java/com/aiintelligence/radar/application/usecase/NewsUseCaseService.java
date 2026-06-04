package com.aiintelligence.radar.application.usecase;

import com.aiintelligence.radar.application.port.in.FetchAndSaveNewsUseCase;
import com.aiintelligence.radar.application.port.in.GetNewsQuery;
import com.aiintelligence.radar.application.port.out.NewsRepositoryPort;
import com.aiintelligence.radar.application.port.out.RssProviderPort;
import com.aiintelligence.radar.domain.model.News;
import com.aiintelligence.radar.domain.policy.NewsSavePolicy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class NewsUseCaseService implements FetchAndSaveNewsUseCase, GetNewsQuery {

    private static final Logger log = LoggerFactory.getLogger(NewsUseCaseService.class);

    private final NewsRepositoryPort newsRepositoryPort;
    private final RssProviderPort rssProviderPort;
    private final NewsSavePolicy newsSavePolicy;

    public NewsUseCaseService(
            NewsRepositoryPort newsRepositoryPort,
            RssProviderPort rssProviderPort,
            NewsSavePolicy newsSavePolicy
    ) {
        this.newsRepositoryPort = newsRepositoryPort;
        this.rssProviderPort = rssProviderPort;
        this.newsSavePolicy = newsSavePolicy;
    }

    @Override
    @Transactional
    public int fetchAndSave() {
        List<News> fetchedItems = rssProviderPort.fetchAll();
        int savedCount = 0;

        for (News news : fetchedItems) {
            if (newsSavePolicy.shouldSave(news)) {
                newsRepositoryPort.save(news);
                savedCount++;
            }
        }

        log.info("RSS fetch completed: fetched={}, saved={}", fetchedItems.size(), savedCount);
        return savedCount;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<News> getAll(Pageable pageable) {
        return newsRepositoryPort.findAll(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public List<News> getByDate(LocalDate date) {
        return newsRepositoryPort.findByPublishedDate(date);
    }
}
