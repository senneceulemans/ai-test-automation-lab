package com.example.petstore;

import com.example.petstore.client.PetApiClient;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.hamcrest.Matchers.*;

@ExtendWith(PicoContainerExtension.class)
class AddPetTest {

    private static final String ADD_PET_PATH = "/pet";

    @Test
    void addPetWithValidPet_returnsPetAndTimeUnder2s(PetApiClient petApi) {
        int petId = nextPetId();

        try {
            petApi.post(ADD_PET_PATH, petJson(petId))
                .then()
                .statusCode(200)
                .body("id", equalTo(petId))
                .body("name", equalTo("TestPet-" + petId))
                .body("status", equalTo("available"))
                .time(lessThan(2000L));
        } finally {
            petApi.delete(ADD_PET_PATH + "/" + petId);
        }
    }

    @Test
    void addPetWithMalformedJson_returns400AndTimeUnder2s(PetApiClient petApi) {
        petApi.post(ADD_PET_PATH, "{ not valid json")
            .then()
            .statusCode(400)
            .time(lessThan(2000L));
    }

    private static int nextPetId() {
        return (int) (System.currentTimeMillis() % 1000000);
    }

    private static String petJson(int petId) {
        return """
            {
              "id": %d,
              "name": "TestPet-%d",
              "category": { "id": 1, "name": "dog" },
              "photoUrls": [ "https://example.com/pet.png" ],
              "status": "available",
              "tags": [ { "id": 1, "name": "test" } ]
            }
            """.formatted(petId, petId);
    }
}
