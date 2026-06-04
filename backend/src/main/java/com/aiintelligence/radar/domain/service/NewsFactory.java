package com.aiintelligence.radar.domain.service;

import com.aiintelligence.radar.domain.model.News;
import com.aiintelligence.radar.domain.model.SourcePlatform;

import java.time.OffsetDateTime;

public final class NewsFactory {

    private NewsFactory() {
    }

    public static News createNew(
            String title,
            String summary,
            String url,
            SourcePlatform sourcePlatform,
            OffsetDateTime publishedAt
    ) {
        return new News(
                null,
                title,
                summary,
                url,
                sourcePlatform,
                publishedAt,
                OffsetDateTime.now()
        );
    }
}
