package com.encurtador_url.service;

import com.encurtador_url.domain.entity.UrlMapping;
import com.encurtador_url.dto.request.UrlMappingRequest;
import com.encurtador_url.dto.response.UrlLinkResponse;
import com.encurtador_url.dto.response.UrlMappingResponse;
import com.encurtador_url.exception.CodeInvalidException;
import com.encurtador_url.repository.UrlMappingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;

@Service
public class UrlMappingService {

    private final UrlMappingRepository urlMappingRepository;
    private static final String ALFABETO = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final SecureRandom RANDOM = new SecureRandom();

    public UrlMappingService(UrlMappingRepository urlMappingRepository) {
        this.urlMappingRepository = urlMappingRepository;
    }

    @Transactional
    public UrlMappingResponse generateCode(UrlMappingRequest urlMappingRequest) {
        UrlMapping urlMapping = new UrlMapping();
        String code;
        while (true) {
            code = gerar(7);
            var exist = urlMappingRepository.findByCode(code);
            if (exist.isEmpty()) {
                urlMapping.setCode(code);
                break;
            }
        }
        urlMapping.setOriginalUrl(urlMappingRequest.url());
        var url = urlMappingRepository.save(urlMapping);
        return new UrlMappingResponse(url.getOriginalUrl(), url.getCode());
    }

    @Transactional(readOnly = true)
    public UrlLinkResponse findByCode(String code) {
        var url  = urlMappingRepository.findByCode(code).orElseThrow(() -> new CodeInvalidException("Código não encontrado: " + code));
        return new UrlLinkResponse(url.getOriginalUrl());
    }

    public static String gerar(int tamanho) {
        StringBuilder sb = new StringBuilder(tamanho);
        for (int i = 0; i < tamanho; i++) {
            int indice = RANDOM.nextInt(ALFABETO.length());
            sb.append(ALFABETO.charAt(indice));
        }
        return sb.toString();
    }

}
