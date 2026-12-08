package com.chantboyadjian.blog.controller;

import com.chantboyadjian.blog.dto.ArticleResponseDTO;
import com.chantboyadjian.blog.dto.ArticleSummaryDTO;
import com.chantboyadjian.blog.dto.CreateArticleRequestDTO;
import com.chantboyadjian.blog.service.CreateArticleService;
import com.chantboyadjian.blog.service.GetArticleService;

import jakarta.validation.Valid;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/articles")
public class ArticleController {

    private final CreateArticleService createArticleService;
    private final GetArticleService getArticleService;

    public ArticleController(CreateArticleService createArticleService, GetArticleService getArticleService) {
        this.createArticleService = createArticleService;
        this.getArticleService = getArticleService;
    }

    @PostMapping
    public ResponseEntity<ArticleResponseDTO> create(@Valid @RequestBody CreateArticleRequestDTO request) {
        ArticleResponseDTO created = createArticleService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public List<ArticleSummaryDTO> list(
            @RequestParam(required = false) String topic,
            @RequestParam(defaultValue = "20") int limit) {
        return getArticleService.list(topic, limit);
    }

    @GetMapping("/{slug}")
    public ArticleResponseDTO getBySlug(@PathVariable String slug) {
        return getArticleService.getBySlug(slug);
    }
}
