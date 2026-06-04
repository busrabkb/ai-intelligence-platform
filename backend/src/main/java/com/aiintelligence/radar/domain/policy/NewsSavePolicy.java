package com.aiintelligence.radar.domain.policy;

import com.aiintelligence.radar.domain.model.News;

public interface NewsSavePolicy {
    boolean shouldSave(News news);
}
