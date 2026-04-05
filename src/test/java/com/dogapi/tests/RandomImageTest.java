package com.dogapi.tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RandomImageTest {

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = "https://dog.ceo/api";
    }

    @Test
    @DisplayName("Deve retornar status 200")
    void deveRetornarStatus200() {
        RestAssured
            .given()
            .when()
                .get("/breeds/image/random")
            .then()
                .statusCode(200);
    }

    @Test
    @DisplayName("Deve conter o campo 'status' com valor 'success'")
    void deveConterStatusSuccess() {
        Response response = RestAssured
            .given()
            .when()
                .get("/breeds/image/random")
            .then()
                .extract().response();

        String status = response.jsonPath().getString("status");
        assertEquals("success", status, "Campo 'status' deve ser 'success'");
    }

    @Test
    @DisplayName("Deve retornar uma URL de imagem válida")
    void deveRetornarUrlDeImagemValida() {
        Response response = RestAssured
            .given()
            .when()
                .get("/breeds/image/random")
            .then()
                .extract().response();

        String imageUrl = response.jsonPath().getString("message");
        assertNotNull(imageUrl, "URL da imagem não deve ser nula");
        assertTrue(imageUrl.startsWith("https://"), "URL deve começar com https://");
        assertTrue(imageUrl.endsWith(".jpg") || imageUrl.endsWith(".png"),
            "URL deve terminar com .jpg ou .png");
        System.out.println("Sucesso - Imagem retornada: " + imageUrl);
    }

    @Test
    @DisplayName("Duas chamadas devem retornar imagens diferentes")
    void duasChamadasDevemRetornarImagensDiferentes() {
        String url1 = RestAssured
            .given()
            .when()
                .get("/breeds/image/random")
            .then()
                .extract().jsonPath().getString("message");

        String url2 = RestAssured
            .given()
            .when()
                .get("/breeds/image/random")
            .then()
                .extract().jsonPath().getString("message");

        assertNotEquals(url1, url2, "Duas chamadas consecutivas devem retornar imagens diferentes");
        System.out.println("Sucesso - Imagem 1: " + url1);
        System.out.println("Sucesso - Imagem 2: " + url2);
    }
}