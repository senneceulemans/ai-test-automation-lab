package com.example.petstore;

import com.example.petstore.client.PetApiClient;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import java.util.Map;

import static org.hamcrest.Matchers.*;

@ExtendWith(PicoContainerExtension.class)
class FindPetsByStatusTest {

    private static final String FIND_BY_STATUS_PATH = "/pet/findByStatus";

    @Test
    void getPetsByStatusReturnsNonEmptyList(PetApiClient petApi) {
        petApi.get(FIND_BY_STATUS_PATH, Map.of("status", "available"))
            .then()
            .statusCode(200)
            .body("$", notNullValue())
            .body("$", not(hasSize(0)));
    }
}
