package com.luanviana.agenciatransfusional.controller;

import com.luanviana.agenciatransfusional.domain.entity.BolsaSangue;
import com.luanviana.agenciatransfusional.repository.BolsaSangueRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bolsas")
@RequiredArgsConstructor
public class BolsaSangueController {

    private final BolsaSangueRepository repository;

    @PostMapping
    public ResponseEntity<BolsaSangue> criar (@Valid @RequestBody BolsaSangue bolsaSangue) {
        BolsaSangue salva = repository.save(bolsaSangue);
        return ResponseEntity.status(201).body(salva);
    }

    @GetMapping
    public  ResponseEntity<List<BolsaSangue>> listar() {
        return  ResponseEntity.ok(repository.findAll());
    }
}
