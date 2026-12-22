package com.encurtador_url.dto.request;

import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.URL;

public record UrlMappingRequest(
        @NotBlank
        @URL(regexp = "^https?://.*")
        String url
) {
}
