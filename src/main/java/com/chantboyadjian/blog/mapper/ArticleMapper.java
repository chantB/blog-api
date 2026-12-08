package com.chantboyadjian.blog.mapper;

import org.springframework.stereotype.Component;

import com.chantboyadjian.blog.dto.ArticleResponseDTO;
import com.chantboyadjian.blog.dto.ArticleSummaryDTO;
import com.chantboyadjian.blog.entity.Article;

@Component
public class ArticleMapper {

    public ArticleResponseDTO toResponse(Article a) {
        return new ArticleResponseDTO(
                a.getId(), a.getSlug(), a.getTitle(), a.getSummary(), a.getTopic(),
                a.getPublishedAt(), a.getCoverImage(), a.getCoverAlt(), a.getContentMd());
    }

    public ArticleSummaryDTO toSummary(Article a) {
        return new ArticleSummaryDTO(
                a.getId(), a.getSlug(), a.getTitle(), a.getSummary(), a.getTopic(),
                a.getPublishedAt(), a.getCoverImage(), a.getCoverAlt());
    }
}
