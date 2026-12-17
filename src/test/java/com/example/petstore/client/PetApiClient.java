package com.example.petstore.client;

import com.example.petstore.config.PetstoreConfig;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class PetApiClient {

    public PetApiClient(PetstoreConfig config) {
        RestAssured.baseURI = config.baseUri();
    }

    public Response get(String path) {
        return given().get(path);
    }

    public Response get(String path, Map<String, String> queryParams) {
        return given().queryParams(queryParams).get(path);
    }

    public Response post(String path, String jsonBody) {
        return given()
            .contentType("application/json")
            .body(jsonBody)
            .post(path);
    }

    public Response delete(String path) {
        return given().delete(path);
    }
}
