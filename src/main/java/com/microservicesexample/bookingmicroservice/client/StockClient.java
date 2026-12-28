package com.microservicesexample.bookingmicroservice.client;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

/** Consulta el microservicio de stock reenviando el token del usuario. */
@Component
public class StockClient {

    private static final String URL = "http://stock-microservice/api/stock/{code}?quantity={quantity}";

    private final RestTemplate restTemplate;

    public StockClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public boolean isAvailable(String code, int quantity, String token) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        try {
            return Boolean.TRUE.equals(restTemplate
                    .exchange(URL, HttpMethod.GET, new HttpEntity<>(headers), Boolean.class, code, quantity)
                    .getBody());
        } catch (HttpClientErrorException.NotFound e) {
            return false;
        }
    }
}
