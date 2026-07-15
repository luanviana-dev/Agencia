package com.luanviana.agenciatransfusional.dto;

import java.time.LocalDateTime;

public record TransfusaoResponseDTO(
        Long id,
        String pacienteNome,
        String tipoSanguineo,
        String numeroBolsa,
        LocalDateTime dataTransfusao
) {}