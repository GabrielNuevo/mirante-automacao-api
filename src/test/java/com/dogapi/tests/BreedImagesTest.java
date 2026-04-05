package com.dogapi.tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class BreedImagesTest {

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = "https://dog.ceo/api";
    }

    @Test
    @DisplayName("Deve retornar status 200 para raça válida")
    void deveRetornarStatus200ParaRacaValida() {
        RestAssured
            .given()
            .when()
                .get("/breed/labrador/images")
            .then()
                .statusCode(200);
    }

    @Test
    @DisplayName("Deve conter o campo 'status' com valor 'success'")
    void deveConterStatusSuccess() {
        Response response = RestAssured
            .given()
            .when()
                .get("/breed/labrador/images")
            .then()
                .extract().response();

        String status = response.jsonPath().getString("status");
        assertEquals("success", status, "Campo 'status' deve ser 'success'");
    }

    @Test
    @DisplayName("Deve retornar lista de imagens não vazia")
    void deveRetornarListaDeImagens() {
        Response response = RestAssured
            .given()
            .when()
                .get("/breed/labrador/images")
            .then()
                .extract().response();

        List<String> images = response.jsonPath().getList("message");
        assertNotNull(images, "Lista de imagens não deve ser nula");
        assertFalse(images.isEmpty(), "Lista de imagens não deve estar vazia");
        System.out.println("Sucesso - Total de imagens encontradas: " + images.size());
    }

    @Test
    @DisplayName("Todas as imagens devem ser URLs válidas")
    void todasImagensDevemSerUrlsValidas() {
        Response response = RestAssured
            .given()
            .when()
                .get("/breed/labrador/images")
            .then()
                .extract().response();

        List<String> images = response.jsonPath().getList("message");
        for (String url : images) {
            assertTrue(url.startsWith("https://"), "URL inválida encontrada: " + url);
            assertTrue(url.endsWith(".jpg") || url.endsWith(".png"),
                "Imagem sem extensão válida: " + url);
        }
        System.out.println("Sucesso - Todas as " + images.size() + " URLs são válidas");
    }

    @Test
    @DisplayName("Deve retornar status 404 para raça inexistente")
    void deveRetornar404ParaRacaInexistente() {
        Response response = RestAssured
            .given()
            .when()
                .get("/breed/racainexistente/images")
            .then()
                .extract().response();

        assertEquals(404, response.getStatusCode(), "Raça inexistente deve retornar 404");
        System.out.println("Sucesso - Raça inválida retornou status: " + response.getStatusCode());
    }
}