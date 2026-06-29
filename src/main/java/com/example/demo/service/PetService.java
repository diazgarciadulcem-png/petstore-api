package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.cliente.PetStoreClient;
import com.example.demo.model.request.PetRequest;
import com.example.demo.model.response.PetResponse;
import com.example.demo.model.response.TransactionResponse;

@Service
public class PetService {

    private final PetStoreClient petStoreClient;

    public PetService(PetStoreClient petStoreClient) {
        this.petStoreClient = petStoreClient;
    }

    public PetResponse getPetById(Long petId) {
        System.out.println("Buscando mascota con ID: " + petId);
        return petStoreClient.getPetById(petId);
    }

    public TransactionResponse savePet(PetRequest petRequest) {
        System.out.println("Guardando mascota: " + petRequest.getName());
        PetResponse response = petStoreClient.savePet(petRequest);
        return new TransactionResponse(response.getStatus(), response.getName());    }
}