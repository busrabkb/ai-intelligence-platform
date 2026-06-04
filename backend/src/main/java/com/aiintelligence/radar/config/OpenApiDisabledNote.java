package com.aiintelligence.radar.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class OpenApiDisabledNote {
    private static final Logger log = LoggerFactory.getLogger(OpenApiDisabledNote.class);

    @EventListener(ApplicationReadyEvent.class)
    public void note() {
        log.info("API documentation dependency is not included in MVP. Add springdoc-openapi if needed.");
    }
}
