package com.aiintelligence.radar.security;

import com.aiintelligence.radar.config.SecurityProperties;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Component
public class RateLimitFilter extends OncePerRequestFilter {

    private final SecurityProperties properties;
    private final Map<String, WindowCounter> counters = new ConcurrentHashMap<>();
    private final AntPathMatcher pathMatcher = new AntPathMatcher();

    public RateLimitFilter(SecurityProperties properties) {
        this.properties = properties;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        if (!properties.getRateLimit().isEnabled() || !pathMatcher.match("/api/**", request.getServletPath())) {
            filterChain.doFilter(request, response);
            return;
        }

        String key = resolveClientKey(request);
        int limit = properties.getRateLimit().getRequestsPerMinute();
        long nowMinute = Instant.now().getEpochSecond() / 60;

        WindowCounter counter = counters.computeIfAbsent(key, unused -> new WindowCounter(nowMinute));
        synchronized (counter) {
            if (counter.minute != nowMinute) {
                counter.minute = nowMinute;
                counter.count.set(0);
            }
            int current = counter.count.incrementAndGet();
            response.setHeader("X-RateLimit-Limit", String.valueOf(limit));
            response.setHeader("X-RateLimit-Remaining", String.valueOf(Math.max(limit - current, 0)));
            if (current > limit) {
                response.setStatus(HttpServletResponse.SC_TOO_MANY_REQUESTS);
                response.setContentType("application/json");
                response.getWriter().write("{\"status\":429,\"error\":\"TOO_MANY_REQUESTS\",\"message\":\"Rate limit exceeded\"}");
                return;
            }
        }

        filterChain.doFilter(request, response);
    }

    private String resolveClientKey(HttpServletRequest request) {
        String forwardedFor = request.getHeader("X-Forwarded-For");
        if (forwardedFor != null && !forwardedFor.isBlank()) {
            return forwardedFor.split(",")[0].trim();
        }
        return request.getRemoteAddr();
    }

    private static class WindowCounter {
        private long minute;
        private final AtomicInteger count = new AtomicInteger(0);

        private WindowCounter(long minute) {
            this.minute = minute;
        }
    }
}
