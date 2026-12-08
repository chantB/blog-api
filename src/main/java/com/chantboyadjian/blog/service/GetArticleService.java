package com.chantboyadjian.blog.service;

import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.chantboyadjian.blog.dto.ArticleResponseDTO;
import com.chantboyadjian.blog.dto.ArticleSummaryDTO;
import com.chantboyadjian.blog.entity.Article;
import com.chantboyadjian.blog.repository.ArticleRepository;
import com.chantboyadjian.blog.mapper.ArticleMapper;

import java.util.List;

@Service
public class GetArticleService {

    private final ArticleRepository repository;
    private final ArticleMapper mapper;

    public GetArticleService(ArticleRepository repository, ArticleMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    private static final int MAX_LIMIT = 50;

    @Transactional(readOnly = true)
    public List<ArticleSummaryDTO> list(String topic, int limit) {
        PageRequest page = PageRequest.of(0, Math.min(Math.max(limit, 1), MAX_LIMIT));

        List<Article> articles = (topic == null || topic.isBlank())
                ? repository.findAllByOrderByPublishedAtDesc(page)
                : repository.findByTopicOrderByPublishedAtDesc(topic, page);

        return articles.stream().map(this::toSummary).toList();
    }

    @Transactional(readOnly = true)
    public ArticleResponseDTO getBySlug(String slug) {
        return repository.findBySlug(slug)
                .map(mapper::toResponse)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Article '" + slug + "' not found"));
    }

    private ArticleSummaryDTO toSummary(Article a) {
        return new ArticleSummaryDTO(
                a.getId(), a.getSlug(), a.getTitle(), a.getSummary(), a.getTopic(),
                a.getPublishedAt(), a.getCoverImage(), a.getCoverAlt());
    }

}
