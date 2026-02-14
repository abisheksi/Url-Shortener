package com.example.shorten.controllers;

import com.example.shorten.models.UrlDto;
import com.example.shorten.services.UrlService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
                .status(HttpStatus.FOUND)
                .headers(headers)
                .build();
    }

    @PostMapping("/shorten")
    public void addUrl(@RequestBody UrlDto urlDto) {
        urlService.addUrl(urlDto.getUrlValue());
    }
}
