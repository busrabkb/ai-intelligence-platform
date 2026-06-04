package com.aiintelligence.radar.domain.rss;

import com.aiintelligence.radar.domain.model.SourcePlatform;
import org.springframework.stereotype.Component;

@Component
public class EnumBasedRssSourceResolverStrategy implements RssSourceResolverStrategy {

    @Override
    public SourcePlatform resolve(String sourcePlatformName) {
        try {
            return SourcePlatform.valueOf(sourcePlatformName);
        } catch (Exception ex) {
            return SourcePlatform.OTHER;
        }
    }
}
