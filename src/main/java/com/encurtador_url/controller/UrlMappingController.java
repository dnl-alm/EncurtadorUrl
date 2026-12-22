package com.encurtador_url.controller;

import com.encurtador_url.dto.request.UrlMappingRequest;
import com.encurtador_url.dto.response.UrlLinkResponse;
import com.encurtador_url.dto.response.UrlMappingResponse;
import com.encurtador_url.service.UrlMappingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@Controller
@RequestMapping("/urls")
public class UrlMappingController {

    private final UrlMappingService urlMappingService;

    public UrlMappingController(UrlMappingService urlMappingService) {
        this.urlMappingService = urlMappingService;
    }

    @GetMapping("/{code}")
    public ResponseEntity<UrlLinkResponse> findByCode(@PathVariable String code) {
        return ResponseEntity.ok(urlMappingService.findByCode(code));
    }

    @PostMapping
    public ResponseEntity<UrlMappingResponse> generateCode(@Valid @RequestBody UrlMappingRequest urlMappingRequest) {
        var url = urlMappingService.generateCode(urlMappingRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(url);
    }

}
