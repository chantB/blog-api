package com.chantboyadjian.blog.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CreateArticleRequestDTO(
                @NotBlank @Size(max = 200) String title,

                @Pattern(regexp = "^[a-z0-9]+(?:-[a-z0-9]+)*$", message = "slug must be lowercase letters, digits and hyphens") String slug,

                @NotBlank @Size(max = 500) String summary,

                @NotBlank String topic,

                String coverImage,
                String coverAlt,

                @NotBlank String content) {
}
