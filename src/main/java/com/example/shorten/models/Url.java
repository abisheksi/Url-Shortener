package com.example.shorten.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "UrlMapping")
public class Url {
    @Id
    private String lookupKey;
    private String urlValue;
}
