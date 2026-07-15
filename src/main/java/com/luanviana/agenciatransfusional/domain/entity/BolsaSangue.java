package com.luanviana.agenciatransfusional.domain.entity;

import com.luanviana.agenciatransfusional.domain.enums.FatorRh;
import com.luanviana.agenciatransfusional.domain.enums.StatusBolsa;
import com.luanviana.agenciatransfusional.domain.enums.TipoABO;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
public class BolsaSangue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Tipo ABO obrigatório")
    @Enumerated(EnumType.STRING)
    private TipoABO abo;

    @Enumerated(EnumType.STRING)
    private FatorRh rh;

    private LocalDate dataColeta;
    private LocalDate dataValidade;

    @NotBlank(message = "Numero obrigatório")
    private String numeroBolsa;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, unique = true)
    private StatusBolsa status;

    @PrePersist
    @PreUpdate
    public void converterMaiusculo(){
        if (numeroBolsa != null) {
            this.numeroBolsa = numeroBolsa.trim().toUpperCase();
        }
    }
}
