package com.example.shorten.repos;

import com.example.shorten.models.Url;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UrlRepo extends JpaRepository<Url, String> {

    Url findUrlByLookupKey(String lookupKey);
}
