package com.testmuh.tests;

import com.testmuh.config.ApiConfig;
import com.testmuh.config.BaseTest;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;


// jsonplaceholder.typicode.com üzerindeki /posts endpointini kullanıyoruz
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class GetUserTests extends BaseTest {

    // TEST 1: tüm post listesini çekiyoruz
    @Test
    @Order(1)
    @DisplayName("GET /posts - tüm postları listele")
    void getAllPosts() {

       
        Response response = given()
            .spec(requestSpec)              // ortak ayarlar BaseTest'te tanımlandı
        .when()
            .get(ApiConfig.POSTS_ENDPOINT);

        response.then()
            .statusCode(200)                             
            .body("$", hasSize(100))                    
            .body("[0].id", equalTo(1))                  
            .body("[0].title", not(emptyOrNullString())); 

        // yanıt süresinin 5 saniyenin altında olup olmadığını kontrol ediyoruz
        assertTrue(response.getTime() < ApiConfig.MAX_RESPONSE_TIME,
            "Yanıt süresi: " + response.getTime() + "ms");

        System.out.println("  STATUS CODE : " + response.getStatusCode());
        System.out.println("  BODY        : 100 post döndü, ilk id=" + response.jsonPath().getInt("[0].id"));
        System.out.println("  YANIT SURESİ: " + response.getTime() + "ms (< " + ApiConfig.MAX_RESPONSE_TIME + "ms)");
    }

    // TEST 2: id ile tek bir post çekiyoruz ve değerleri kontrol ediyoruz
    @Test
    @Order(2)
    @DisplayName("GET /posts/1 - tek post")
    void getPostById() {

        Response response = given()
            .spec(requestSpec)
        .when()
            .get(ApiConfig.POSTS_ENDPOINT + "/1");    // /posts/1 adresine istek

        // dönen verinin doğruluğunu kontrol ediyoruz
        response.then()
            .statusCode(200)
            .body("id", equalTo(1))                   
            .body("userId", equalTo(1))
            .body("title", not(emptyOrNullString()));

        // yanıt süresi kontrolü
        assertTrue(response.getTime() < ApiConfig.MAX_RESPONSE_TIME,
            "Yanıt süresi: " + response.getTime() + "ms");

        System.out.println("  STATUS CODE : " + response.getStatusCode());
        System.out.println("  BODY        : id=" + response.jsonPath().getInt("id") + ", title mevcut");
        System.out.println("  YANIT SURESİ: " + response.getTime() + "ms (< " + ApiConfig.MAX_RESPONSE_TIME + "ms)");
    }

    // TEST 3: yanıt süresini ayrıca ölçüp raporluyoruz
    @Test
    @Order(3)
    @DisplayName("GET /posts - yanıt süresi 5 saniyenin altında olmalı")
    void responseTime() {

        Response response = given()
            .spec(requestSpec)
        .when()
            .get(ApiConfig.POSTS_ENDPOINT);

        assertEquals(200, response.getStatusCode());

        assertTrue(response.getTime() < ApiConfig.MAX_RESPONSE_TIME,
            "Yanıt süresi: " + response.getTime() + "ms");

        System.out.println("  STATUS CODE : " + response.getStatusCode());
        System.out.println("  YANIT SURESİ: " + response.getTime() + "ms (< " + ApiConfig.MAX_RESPONSE_TIME + "ms)");
    }
}
