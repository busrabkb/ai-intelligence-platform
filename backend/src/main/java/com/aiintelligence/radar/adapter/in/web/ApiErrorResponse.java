package com.aiintelligence.radar.adapter.in.web;

import java.time.OffsetDateTime;

public record ApiErrorResponse(
        OffsetDateTime timestamp,
        int status,
        String errorCode,
        String message,
        String path,
        String correlationId
) {
}
