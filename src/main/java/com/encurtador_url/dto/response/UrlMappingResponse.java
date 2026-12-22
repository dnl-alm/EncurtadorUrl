package com.encurtador_url.dto.response;

public record UrlMappingResponse(
        String originalUrl,
        String code
) {
}
