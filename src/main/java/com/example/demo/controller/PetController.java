package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.request.PetRequest;
import com.example.demo.model.response.PetResponse;
import com.example.demo.model.response.TransactionResponse;
import com.example.demo.service.PetService;

@RestController
@RequestMapping("/api/pet")
public class PetController {

    private final PetService petService;

    public PetController(PetService petService) {
        this.petService = petService;
    }

    @GetMapping("/{petId}")
    public ResponseEntity<PetResponse> getPetById(@PathVariable Long petId) {
        return ResponseEntity.ok(petService.getPetById(petId));
    }
    @PostMapping
    public ResponseEntity<TransactionResponse> savePet(@RequestBody PetRequest petRequest) {
        return ResponseEntity.status(201).body(petService.savePet(petRequest));
    }
}