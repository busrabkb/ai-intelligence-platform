package com.aiintelligence.radar.adapter.out.rss;

import com.aiintelligence.radar.application.port.out.RssProviderPort;
import com.aiintelligence.radar.domain.model.News;
import com.aiintelligence.radar.domain.model.SourcePlatform;
import com.aiintelligence.radar.domain.rss.RssSourceResolverStrategy;
import com.aiintelligence.radar.domain.service.NewsFactory;
import com.rometools.rome.feed.synd.SyndEntry;
import com.rometools.rome.feed.synd.SyndFeed;
import com.rometools.rome.io.SyndFeedInput;
import com.rometools.rome.io.XmlReader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Component
public class RssFeedAdapter implements RssProviderPort {

    private static final Logger log = LoggerFactory.getLogger(RssFeedAdapter.class);

    private final RssProperties properties;
    private final RssSourceResolverStrategy sourceResolverStrategy;

    public RssFeedAdapter(RssProperties properties, RssSourceResolverStrategy sourceResolverStrategy) {
        this.properties = properties;
        this.sourceResolverStrategy = sourceResolverStrategy;
    }

    @Override
    public List<News> fetchAll() {
        List<News> all = new ArrayList<>();
        for (RssProperties.FeedConfig feed : properties.getFeeds()) {
            all.addAll(fetchSingleFeed(feed));
        }
        return all;
    }

    private List<News> fetchSingleFeed(RssProperties.FeedConfig feedConfig) {
        List<News> results = new ArrayList<>();
        try {
            URI uri = URI.create(feedConfig.getUrl());
            SyndFeedInput input = new SyndFeedInput();
            SyndFeed feed = input.build(new XmlReader(uri.toURL()));

            SourcePlatform sourcePlatform = sourceResolverStrategy.resolve(feedConfig.getSourcePlatform());
            for (SyndEntry entry : feed.getEntries()) {
                String link = entry.getLink();
                if (link == null || link.isBlank()) {
                    continue;
                }

                Date publishedDate = entry.getPublishedDate() != null ? entry.getPublishedDate() : new Date();
                OffsetDateTime publishedAt = publishedDate.toInstant().atOffset(ZoneOffset.UTC);
                String summary = entry.getDescription() != null ? entry.getDescription().getValue() : "";

                News news = NewsFactory.createNew(
                        entry.getTitle(),
                        stripHtml(summary),
                        link,
                        sourcePlatform,
                        publishedAt
                );
                results.add(news);
            }
        } catch (Exception ex) {
            log.warn("Failed to parse RSS feed '{}': {}", feedConfig.getName(), ex.getMessage());
        }
        return results;
    }

    private String stripHtml(String input) {
        return input == null ? "" : input.replaceAll("<[^>]+>", "").trim();
    }
}
