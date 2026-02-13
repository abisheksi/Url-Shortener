package com.example.shorten.services;

import com.example.shorten.models.Url;
import com.example.shorten.repos.UrlRepo;
import org.springframework.stereotype.Service;

@Service
public class UrlService {

    private final UrlRepo urlRepo;

    public UrlService(UrlRepo urlRepo) {
        this.urlRepo = urlRepo;
    }

    public String findUrl(String lookupKey) {
        return urlRepo.findUrlByLookupKey(lookupKey).getUrlValue();
    }

    public void addUrl(String urlValue){
        // Generate a unique base64 code and map to url
    }

}
