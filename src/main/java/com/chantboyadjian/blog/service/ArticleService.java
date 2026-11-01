package com.chantboyadjian.blog.service;

import com.chantboyadjian.blog.dto.ArticleResponseDTO;
import com.chantboyadjian.blog.dto.CreateArticleRequestDTO;
import com.chantboyadjian.blog.entity.Article;
import com.chantboyadjian.blog.repository.ArticleRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.text.Normalizer;
import java.util.Locale;

@Service
public class ArticleService {

        private final ArticleRepository repository;

        public ArticleService(ArticleRepository repository) {
                this.repository = repository;
        }

        public ArticleResponseDTO create(CreateArticleRequestDTO request) {
                String slug = (request.slug() == null || request.slug().isBlank())
                                ? slugify(request.title())
                                : request.slug();

                if (repository.existsBySlug(slug)) {
                        throw new ResponseStatusException(HttpStatus.CONFLICT,
                                        "An article with slug '" + slug + "' already exists");
                }

                Article saved = repository.save(new Article(
                                slug,
                                request.title(),
                                request.summary(),
                                request.topic(),
                                request.coverImage(),
                                request.coverAlt(),
                                request.content()));

                return toResponse(saved);
        }

        private ArticleResponseDTO toResponse(Article a) {
                return new ArticleResponseDTO(
                                a.getId(), a.getSlug(), a.getTitle(), a.getSummary(), a.getTopic(),
                                a.getPublishedAt(), a.getCoverImage(), a.getCoverAlt(), a.getContentMd());
        }

        private String slugify(String text) {
                String normalized = Normalizer.normalize(text, Normalizer.Form.NFD)
                                .replaceAll("\\p{M}", "");
                return normalized.toLowerCase(Locale.ROOT)
                                .replaceAll("[^a-z0-9]+", "-")
                                .replaceAll("(^-+|-+$)", "");
        }
}