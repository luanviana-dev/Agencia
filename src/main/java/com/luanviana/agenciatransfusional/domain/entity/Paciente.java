package com.luanviana.agenciatransfusional.domain.entity;

import com.luanviana.agenciatransfusional.domain.enums.FatorRh;
import com.luanviana.agenciatransfusional.domain.enums.TipoABO;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Paciente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome obrigatório")
    private String nome;

    @Enumerated(EnumType.STRING)
    private TipoABO abo;

    @Enumerated(EnumType.STRING)
    private FatorRh fatorRh;

    @PrePersist
    @PreUpdate
    public void converterMaiusculo(){
        if (nome != null) {
            this.nome = nome.trim().toUpperCase();
        }
    }

    }


