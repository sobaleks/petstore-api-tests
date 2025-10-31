package com.petstore.clients;

import com.petstore.models.Pet;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class PetClient {
    private static final String BASE_URL = "https://petstore.swagger.io/v2";

    public Response getPetById(Long petId) {
        return given()
                .baseUri(BASE_URL)
                .when()
                .get("/pet/" + petId);
    }

    public Response createPet(Pet pet) {
        return given()
                .baseUri(BASE_URL)
                .contentType("application/json")
                .body(pet)
                .when()
                .post("/pet");
    }

    public Response updatePet(Pet pet) {
        return given()
                .baseUri(BASE_URL)
                .contentType("application/json")
                .body(pet)
                .when()
                .put("/pet");
    }

    public Response deletePetById(Long petId) {
        return given()
                .baseUri(BASE_URL)
                .when()
                .delete("/pet/" + petId);
    }

    public Response getPetsByStatus(String status) {
        return given()
                .baseUri(BASE_URL)
                .queryParam("status", status)
                .when()
                .get("/pet/findByStatus");
    }
}
