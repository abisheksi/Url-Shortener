package com.example.shorten.controllers;

import com.example.shorten.services.UrlService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
public class UrlController {

    private final UrlService urlService;

    public UrlController(UrlService urlService) {
        this.urlService = urlService;
    }

    @GetMapping("/{lookupKey}")
    public ResponseEntity<Void> findUrl(@PathVariable String lookupKey) {
        String urlValue = urlService.findUrl(lookupKey);

        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(URI.create(urlValue));

        return ResponseEntity
                .ok()
                .headers(headers)
                .build();
    }
}
