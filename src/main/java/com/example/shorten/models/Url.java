package com.example.shorten.models;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "UrlMapping")
public class Url {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long urlId;

    private String lookupKey;
    private String urlValue;
}
