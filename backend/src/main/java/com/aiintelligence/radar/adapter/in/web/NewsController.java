package com.aiintelligence.radar.adapter.in.web;

import com.aiintelligence.radar.application.port.in.FetchAndSaveNewsUseCase;
import com.aiintelligence.radar.application.port.in.GetNewsQuery;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/news")
public class NewsController {

    private final GetNewsQuery getNewsQuery;
    private final FetchAndSaveNewsUseCase fetchAndSaveNewsUseCase;

    public NewsController(GetNewsQuery getNewsQuery, FetchAndSaveNewsUseCase fetchAndSaveNewsUseCase) {
        this.getNewsQuery = getNewsQuery;
        this.fetchAndSaveNewsUseCase = fetchAndSaveNewsUseCase;
    }

    @GetMapping
    public ResponseEntity<Page<NewsResponse>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ) {
        Pageable pageable = PageRequest.of(
                Math.max(page, 0),
                Math.max(size, 1),
                Sort.by(Sort.Direction.DESC, "publishedAt")
        );
        Page<NewsResponse> response = getNewsQuery.getAll(pageable).map(NewsResponse::from);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/today")
    public ResponseEntity<List<NewsResponse>> getToday() {
        List<NewsResponse> response = getNewsQuery.getByDate(LocalDate.now())
                .stream()
                .map(NewsResponse::from)
                .toList();
        return ResponseEntity.ok(response);
    }

    @PostMapping("/fetch")
    public ResponseEntity<Map<String, Object>> fetchNow() {
        int saved = fetchAndSaveNewsUseCase.fetchAndSave();
        return ResponseEntity.ok(Map.of(
                "status", "ok",
                "savedCount", saved
        ));
    }
}
