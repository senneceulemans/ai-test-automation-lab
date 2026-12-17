package com.example.petstore.config;

public class PetstoreConfig {

    private final String baseUri;

    public PetstoreConfig() {
        this.baseUri = System.getProperty("petstore.base.uri", "http://localhost:8080/api/v3");
    }

    public String baseUri() {
        return baseUri;
    }
}
