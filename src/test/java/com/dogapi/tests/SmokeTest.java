package com.dogapi.tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SmokeTest {

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = "https://dog.ceo/api";
    }

    @Test
    void apiDeveEstarDisponivel() {
        Response response = RestAssured
                .given()
                .when()
                    .get("/breeds/list/all")
                .then()
                    .extract().response();

        assertEquals(200, response.getStatusCode(), "API deve retornar status 200");
        System.out.println("Sucesso - API respondeu com status: " + response.getStatusCode());
    }
}