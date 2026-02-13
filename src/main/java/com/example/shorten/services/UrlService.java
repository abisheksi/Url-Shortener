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
        return urlRepo.findByLookupKey(lookupKey).getUrlValue();
    }

    public void addUrl(String urlValue){

        Url url =  new Url();
        url.setUrlValue(urlValue);
        url.setLookupKey("abc");

        urlRepo.save(url);
    }

}
