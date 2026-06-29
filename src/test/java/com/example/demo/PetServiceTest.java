package com.example.demo;

import com.example.demo.cliente.PetStoreClient;
import com.example.demo.model.request.PetRequest;
import com.example.demo.model.response.PetResponse;
import com.example.demo.model.response.TransactionResponse;
import com.example.demo.service.PetService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PetServiceTest {

    @Mock
    private PetStoreClient petStoreClient;

    @InjectMocks
    private PetService petService;

    @Test
    void getPetById_returnsResponse() {
        PetResponse mockResponse = new PetResponse();
        mockResponse.setId(3L);
        mockResponse.setName("jack");
        mockResponse.setStatus("available");

        when(petStoreClient.getPetById(3L)).thenReturn(mockResponse);

        PetResponse result = petService.getPetById(3L);

        assertNotNull(result);
        assertEquals(3L, result.getId());
        assertEquals("jack", result.getName());
        verify(petStoreClient, times(1)).getPetById(3L);
    }

    @Test
    void savePet_returnsTransactionResponse() {
        PetRequest request = new PetRequest();
        request.setId(123L);
        request.setName("Firulais");
        request.setStatus("available");

        PetResponse mockResponse = new PetResponse();
        mockResponse.setId(123L);
        mockResponse.setName("Firulais");

        when(petStoreClient.savePet(request)).thenReturn(mockResponse);

        TransactionResponse result = petService.savePet(request);

        assertNotNull(result);
        assertNotNull(result.getTransactionId());
        assertEquals("Mascota guardada exitosamente", result.getMessage());
        verify(petStoreClient, times(1)).savePet(request);
    }
}