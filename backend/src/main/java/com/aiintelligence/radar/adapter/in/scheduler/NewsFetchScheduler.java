package com.aiintelligence.radar.adapter.in.scheduler;

import com.aiintelligence.radar.application.port.in.FetchAndSaveNewsUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "app.scheduler.enabled", havingValue = "true", matchIfMissing = true)
public class NewsFetchScheduler {

    private static final Logger log = LoggerFactory.getLogger(NewsFetchScheduler.class);

    private final FetchAndSaveNewsUseCase fetchAndSaveNewsUseCase;

    public NewsFetchScheduler(FetchAndSaveNewsUseCase fetchAndSaveNewsUseCase) {
        this.fetchAndSaveNewsUseCase = fetchAndSaveNewsUseCase;
    }

    @Scheduled(cron = "${app.scheduler.news-fetch-cron}")
    public void run() {
        int saved = fetchAndSaveNewsUseCase.fetchAndSave();
        log.info("Scheduled RSS fetch finished. Newly saved items: {}", saved);
    }
}
