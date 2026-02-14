package com.example.shorten.services;

import com.example.shorten.models.Url;
import com.example.shorten.repos.UrlRepo;
import com.example.shorten.utils.Base62Encoder;
import org.springframework.stereotype.Service;

@Service
public class UrlService {

    private final UrlRepo urlRepo;

    public UrlService(UrlRepo urlRepo) {
        this.urlRepo = urlRepo;
    }

    public String findUrl(String lookupKey) {
        String urlValue = urlRepo.findByLookupKey(lookupKey).getUrlValue();

        if (!urlValue.startsWith("http://") && !urlValue.startsWith("https://")) {
            urlValue = "https://" + urlValue;
        }

        return urlValue;
    }

    public void addUrl(String urlValue) {

        Url url = new Url();
        url.setUrlValue(urlValue);

        url = urlRepo.save(url);

        url.setLookupKey(Base62Encoder.encode(url.getUrlId()));

        urlRepo.save(url);
    }

}
