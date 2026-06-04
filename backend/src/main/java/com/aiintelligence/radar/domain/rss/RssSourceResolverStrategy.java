package com.aiintelligence.radar.domain.rss;

import com.aiintelligence.radar.domain.model.SourcePlatform;

public interface RssSourceResolverStrategy {
    SourcePlatform resolve(String sourcePlatformName);
}
