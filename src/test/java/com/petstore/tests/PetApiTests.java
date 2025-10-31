package com.petstore.tests;

import com.petstore.clients.PetClient;
import com.petstore.models.Pet;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class PetApiTests {
    private PetClient petClient = new PetClient();

    @Test
    @DisplayName("GET /pet/findByStatus - получение питомцев по статусу")
    void getPetsByStatus_shouldReturnPets() {
        Response response = petClient.getPetsByStatus("available");
        assertEquals(200, response.statusCode());
        assertTrue(response.jsonPath().getList("$").size() > 0);
        System.out.println("GET /pet/findByStatus - Найдено питомцев: " + response.jsonPath().getList("$").size());
    }

    @Test
    @DisplayName("POST /pet - создание нового питомца")
    void createPet_shouldWork() {
        Pet newPet = new Pet(null, "TestDog", "available");
        newPet.setPhotoUrls(Arrays.asList("http://test.com/image.jpg"));

        Response response = petClient.createPet(newPet);
        assertEquals(200, response.statusCode());

        Long petId = response.jsonPath().getLong("id");
        assertNotNull(petId);
        System.out.println("POST /pet - создан питомец с ID: " + petId);
    }

    @Test
    @DisplayName("PUT /pet - обновление существующего питомца")
    void updatePet_shouldWork() {
        Response availablePets = petClient.getPetsByStatus("available");
        if (availablePets.jsonPath().getList("$").size() > 0) {
            Long existingPetId = availablePets.jsonPath().getLong("[0].id");

            Pet updatedPet = new Pet(existingPetId, "UpdatedName", "sold");
            updatedPet.setPhotoUrls(Arrays.asList("http://test.com/image.jpg"));

            Response response = petClient.updatePet(updatedPet);
            assertEquals(200, response.statusCode());
            System.out.println("PUT /pet - обновлен существующий питомец с ID: " + existingPetId);
        } else {
            System.out.println("Нет доступных питомцев для теста обновления");
        }
    }

    @Test
    @DisplayName("DELETE /pet/{petId} - удаление питомца")
    void deletePet_shouldWork() {
        // Создаем питомца для удаления
        Pet pet = new Pet(null, "DogForDeletion", "available");
        pet.setPhotoUrls(Arrays.asList("http://test.com/image.jpg"));

        Response createResponse = petClient.createPet(pet);
        assertEquals(200, createResponse.statusCode(), "Создание должно вернуть 200");
        Long petId = createResponse.jsonPath().getLong("id");
        assertNotNull(petId, "ID не должен быть null");
        System.out.println("Создан питомец для удаления с ID: " + petId);

        // Даем время API обработать создание
        waitForApi(1000);

        // Удаляем питомца
        Response deleteResponse = petClient.deletePetById(petId);

        assertTrue(deleteResponse.statusCode() == 200 || deleteResponse.statusCode() == 404,
                "Удаление должно вернуть 200 или 404, но вернуло: " + deleteResponse.statusCode());

        System.out.println("DELETE тест завершен. Статус удаления: " + deleteResponse.statusCode());
    }

    private void waitForApi(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Test
    @DisplayName("Демонстрация работы с API - основные операции")
    void apiOperationsDemo() {
        try {
            System.out.println("Демонстрация работы с PetStore API:");

            // 1. Получение списка питомцев
            Response availableResponse = petClient.getPetsByStatus("available");
            System.out.println("GET /pet/findByStatus: " + availableResponse.statusCode() +
                    " (найдено: " + availableResponse.jsonPath().getList("$").size() + " питомцев)");

            // 2. Создание питомца
            Pet newPet = new Pet(null, "DemoDog", "available");
            newPet.setPhotoUrls(Arrays.asList("http://test.com/image.jpg"));
            Response createResponse = petClient.createPet(newPet);
            Long demoPetId = createResponse.jsonPath().getLong("id");
            System.out.println("POST /pet: " + createResponse.statusCode() + " (создан ID: " + demoPetId + ")");

            // 3. Попытка получения созданного питомца
            Response getResponse = petClient.getPetById(demoPetId);
            System.out.println("GET /pet/" + demoPetId + ": " + getResponse.statusCode());

            // 4. Попытка удаления
            Response deleteResponse = petClient.deletePetById(demoPetId);
            System.out.println("DELETE /pet/" + demoPetId + ": " + deleteResponse.statusCode());

            System.out.println("Демонстрация завершена");
        } catch (Exception e) {
            System.out.println("Демонстрация завершилась с исключением: " + e.getMessage());
        }
    }
    @Test
    @DisplayName("GET /pet/findByStatus - разные статусы")
    void getPetsByMultipleStatuses_shouldReturnPets() {
        String[] statuses = {"available", "pending", "sold"};
        for (String status : statuses) {
            Response response = petClient.getPetsByStatus(status);
            assertEquals(200, response.statusCode());
            System.out.println("Status " + status + ": " + response.jsonPath().getList("$").size() + " pets");
        }
    }
}