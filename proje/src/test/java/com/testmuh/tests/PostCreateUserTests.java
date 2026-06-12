package com.testmuh.tests;

import com.testmuh.config.ApiConfig;
import com.testmuh.config.BaseTest;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;


@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class PostCreateUserTests extends BaseTest {

    // TEST 1: json body göndererek yeni post oluşturuyoruz
    @Test
    @Order(1)
    @DisplayName("POST /posts - yeni post oluştur")
    void createPost() {

        Map<String, Object> body = new HashMap<>();
        body.put("title", "Test Başlığı");
        body.put("body", "Test içeriği");
        body.put("userId", 1);

        Response response = given()
            .spec(requestSpec)
            .body(body)                             
        .when()
            .post(ApiConfig.POSTS_ENDPOINT);

        assertEquals(201, response.getStatusCode());

        // gönderdiğimiz değerlerin response'ta doğru dönüp dönmediğini kontrol ediyoruz
        response.then()
            .body("title", equalTo("Test Başlığı"))   
            .body("userId", equalTo(1))
            .body("id", notNullValue());              

        assertTrue(response.getTime() < ApiConfig.MAX_RESPONSE_TIME,
            "Yanıt süresi: " + response.getTime() + "ms");

        System.out.println("  STATUS CODE : " + response.getStatusCode());
        System.out.println("  BODY        : title='" + response.jsonPath().getString("title") + "', id=" + response.jsonPath().getInt("id"));
        System.out.println("  YANIT SURESİ: " + response.getTime() + "ms (< " + ApiConfig.MAX_RESPONSE_TIME + "ms)");
    }

    // TEST 2: response body'yi programatik olarak kontrol ediyoruz
    @Test
    @Order(2)
    @DisplayName("POST /posts - response ve süre kontrolü")
    void createPostAndVerify() {

        String expectedTitle = "API Test Projesi";

        Map<String, Object> body = new HashMap<>();
        body.put("title", expectedTitle);
        body.put("body", "Rest Assured ile yazıldı.");
        body.put("userId", 2);

        Response response = given()
            .spec(requestSpec)
            .body(body)
        .when()
            .post(ApiConfig.POSTS_ENDPOINT);

        assertEquals(201, response.getStatusCode());

        assertEquals(expectedTitle, response.jsonPath().getString("title"));
        assertEquals(2, response.jsonPath().getInt("userId"));

        // yanıt süresi 5 saniyenin altında olmalı
        assertTrue(response.getTime() < ApiConfig.MAX_RESPONSE_TIME,
            "POST yanıt süresi: " + response.getTime() + "ms");

        System.out.println("  STATUS CODE : " + response.getStatusCode());
        System.out.println("  BODY        : title='" + response.jsonPath().getString("title") + "', userId=" + response.jsonPath().getInt("userId"));
        System.out.println("  YANIT SURESİ: " + response.getTime() + "ms (< " + ApiConfig.MAX_RESPONSE_TIME + "ms)");
    }
}
