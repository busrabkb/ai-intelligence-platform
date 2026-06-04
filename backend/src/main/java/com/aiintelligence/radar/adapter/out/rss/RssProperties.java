package com.aiintelligence.radar.adapter.out.rss;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;

@ConfigurationProperties(prefix = "app.rss")
public class RssProperties {

    private List<FeedConfig> feeds = List.of();

    public List<FeedConfig> getFeeds() {
        return feeds;
    }

    public void setFeeds(List<FeedConfig> feeds) {
        this.feeds = feeds;
    }

    public static class FeedConfig {
        private String name;
        private String url;
        private String sourcePlatform;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public String getSourcePlatform() {
            return sourcePlatform;
        }

        public void setSourcePlatform(String sourcePlatform) {
            this.sourcePlatform = sourcePlatform;
        }
    }
}
