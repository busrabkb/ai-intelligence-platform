package com.aiintelligence.radar.config;

import com.aiintelligence.radar.adapter.out.rss.RssProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(RssProperties.class)
public class RssConfig {
}
