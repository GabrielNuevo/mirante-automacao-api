package com.dogapi.tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class BreedListTest {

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
                .get("/breeds/list/all")
            .then()
                .statusCode(200);
    }

    @Test
    @DisplayName("Deve conter o campo 'status' com valor 'success'")
    void deveConterStatusSuccess() {
        Response response = RestAssured
            .given()
            .when()
                .get("/breeds/list/all")
            .then()
                .extract().response();

        String status = response.jsonPath().getString("status");
        assertEquals("success", status, "Campo 'status' deve ser 'success'");
    }

    @Test
    @DisplayName("Deve retornar uma lista de raças não vazia")
    void deveRetornarListaDeRacas() {
        Response response = RestAssured
            .given()
            .when()
                .get("/breeds/list/all")
            .then()
                .extract().response();

        Map<String, ?> breeds = response.jsonPath().getMap("message");
        assertNotNull(breeds, "Campo 'message' não deve ser nulo");
        assertFalse(breeds.isEmpty(), "Lista de raças não deve estar vazia");
        System.out.println("Sucesso - Total de raças encontradas: " + breeds.size());
    }
}