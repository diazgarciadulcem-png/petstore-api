package com.example.demo.cliente;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.example.demo.model.request.PetRequest;
import com.example.demo.model.response.PetResponse;

@Component
public class PetStoreClient {

    private static final String BASE_URL = "https://petstore.swagger.io/v2";
    private final RestTemplate restTemplate;

    public PetStoreClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public PetResponse getPetById(Long petId) {
        String url = BASE_URL + "/pet/" + petId;
        return restTemplate.getForObject(url, PetResponse.class);
    }

    public PetResponse savePet(PetRequest petRequest) {
        String url = BASE_URL + "/pet";
        return restTemplate.postForObject(url, petRequest, PetResponse.class);
    }
}