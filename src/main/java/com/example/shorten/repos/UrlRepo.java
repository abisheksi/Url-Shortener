package com.example.shorten.repos;

import com.example.shorten.models.Url;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UrlRepo extends JpaRepository<Url, String> {

    Optional<Url> findByLookupKey(String lookupKey);
}
