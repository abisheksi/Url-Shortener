package com.example.shorten.services;

import com.example.shorten.exceptions.UrlNotFoundException;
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

    //Find url in DB
    public String findUrl(String lookupKey) {

        Url url = urlRepo.findByLookupKey(lookupKey)
                .orElseThrow(UrlNotFoundException::new);

        String urlValue = url.getUrlValue();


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
