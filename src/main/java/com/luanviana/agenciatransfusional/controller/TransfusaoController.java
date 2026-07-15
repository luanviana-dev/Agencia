package com.luanviana.agenciatransfusional.controller;

import com.luanviana.agenciatransfusional.domain.entity.Transfusao;
import com.luanviana.agenciatransfusional.dto.ApiResponse;
import com.luanviana.agenciatransfusional.dto.TransfusaoDTO;
import com.luanviana.agenciatransfusional.dto.TransfusaoResponseDTO;
import com.luanviana.agenciatransfusional.service.TransfusaoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/transfusoes")
@RequiredArgsConstructor
public class TransfusaoController {

    private final TransfusaoService service;

    @PostMapping
    public ResponseEntity<ApiResponse> realizarTransfusao(@RequestBody TransfusaoDTO dto) {
        service.realizarTransfusao(dto);

        ApiResponse response = new ApiResponse(
                "Transfusão realizada com sucesso",
                LocalDateTime.now()
        );

        return ResponseEntity.ok(response);
    }
    @GetMapping
    public ResponseEntity<List<TransfusaoResponseDTO>> listarTransfusao() {
        return ResponseEntity.ok(service.buscarTodos());
    }

    @DeleteMapping
    public ResponseEntity<Void> excluirTransfusao(@PathVariable Long id) {

        service.excluirTransfusao(id);
        return ResponseEntity.noContent().build();
    }
}