package com.chantboyadjian.blog.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chantboyadjian.blog.dto.ArticleResponseDTO;
import com.chantboyadjian.blog.dto.CreateArticleRequestDTO;
import com.chantboyadjian.blog.service.ArticleService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/articles2")
public class ArticleController2 {

    private final ArticleService articleService;

    public ArticleController2(ArticleService articleService) {
        this.articleService = articleService;
    }

    @PostMapping
    private ResponseEntity<ArticleResponseDTO> create(@Valid @RequestBody CreateArticleRequestDTO body) {
        ArticleResponseDTO res = articleService.create(body);
        return ResponseEntity.status(HttpStatus.CREATED).body(res);
    }

}
