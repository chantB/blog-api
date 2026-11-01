package com.chantboyadjian.blog.entity;

import jakarta.persistence.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "articles")
public class Article {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String slug;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false, length = 500)
    private String summary;

    @Column(nullable = false)
    private String topic;

    @Column(name = "cover_image")
    private String coverImage;

    @Column(name = "cover_alt")
    private String coverAlt;

    @Column(name = "content_md", nullable = false, columnDefinition = "TEXT")
    private String contentMd;

    @Column(name = "published_at", nullable = false)
    private Instant publishedAt;

    protected Article() {
    }

    public Article(String slug, String title, String summary, String topic,
            String coverImage, String coverAlt, String contentMd) {
        this.slug = slug;
        this.title = title;
        this.summary = summary;
        this.topic = topic;
        this.coverImage = coverImage;
        this.coverAlt = coverAlt;
        this.contentMd = contentMd;
        this.publishedAt = Instant.now();
    }

    public UUID getId() {
        return id;
    }

    public String getSlug() {
        return slug;
    }

    public String getTitle() {
        return title;
    }

    public String getSummary() {
        return summary;
    }

    public String getTopic() {
        return topic;
    }

    public String getCoverImage() {
        return coverImage;
    }

    public String getCoverAlt() {
        return coverAlt;
    }

    public String getContentMd() {
        return contentMd;
    }

    public Instant getPublishedAt() {
        return publishedAt;
    }
}
