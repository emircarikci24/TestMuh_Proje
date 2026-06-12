package com.testmuh.config;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.BeforeAll;

// tüm test sınıflarının ortak ayarlarını burada yapıyoruz
public abstract class BaseTest {

    // tüm testlerde kullanılacak ortak istek ayarları
    protected static RequestSpecification requestSpec;

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = ApiConfig.BASE_URI;

        // her istekte otomatik olarak eklenen ortak ayarlar
        requestSpec = new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .log(LogDetail.URI)   
                .build();
    }
}
