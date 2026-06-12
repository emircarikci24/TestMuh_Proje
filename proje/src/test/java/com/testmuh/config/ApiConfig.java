package com.testmuh.config;

// api config
public class ApiConfig {

    // api adresi
    public static final String BASE_URI = "https://jsonplaceholder.typicode.com";

    // post endpointi
    public static final String POSTS_ENDPOINT = "/posts";

    // maksimum kabul edilebilir yanıt süresi 5 saniye
    public static final long MAX_RESPONSE_TIME = 5000;

    private ApiConfig() {}
}
