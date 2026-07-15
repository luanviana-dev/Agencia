package com.luanviana.agenciatransfusional.dto;

import java.time.LocalDateTime;

public record ApiResponse(
        String mensagem,
        LocalDateTime data
) {
}
