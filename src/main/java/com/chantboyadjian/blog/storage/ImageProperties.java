package com.chantboyadjian.blog.storage;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "images")
public record ImageProperties(String directory, String baseUrl) {
}