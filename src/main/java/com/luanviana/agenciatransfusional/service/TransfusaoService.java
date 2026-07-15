package com.luanviana.agenciatransfusional.service;

import com.luanviana.agenciatransfusional.domain.entity.BolsaSangue;
import com.luanviana.agenciatransfusional.domain.entity.Paciente;
import com.luanviana.agenciatransfusional.domain.entity.Transfusao;
import com.luanviana.agenciatransfusional.domain.enums.FatorRh;
import com.luanviana.agenciatransfusional.domain.enums.StatusBolsa;
import com.luanviana.agenciatransfusional.domain.enums.TipoABO;
import com.luanviana.agenciatransfusional.dto.TransfusaoDTO;
import com.luanviana.agenciatransfusional.dto.TransfusaoResponseDTO;
import com.luanviana.agenciatransfusional.exception.RegraNegocioException;
import com.luanviana.agenciatransfusional.repository.BolsaSangueRepository;
import com.luanviana.agenciatransfusional.repository.PacienteRepository;
import com.luanviana.agenciatransfusional.repository.TransfusaoRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransfusaoService {

    private final BolsaSangueRepository  bolsaSangueRepository;
    private final TransfusaoRepository transfusaoRepository;
    private final PacienteRepository pacienteRepository;

    @Transactional
    public void realizarTransfusao (TransfusaoDTO dto) {
        BolsaSangue bolsaSangue = bolsaSangueRepository.findByIdForUpdate(dto.bolsaId())
                .orElseThrow(() -> new RuntimeException("Bolsa não encontrada"));


        Paciente paciente = pacienteRepository.findById(dto.pacienteId())
                .orElseThrow(() -> new RuntimeException("Paciente não encontrado"));

        if (bolsaSangue.getStatus() != StatusBolsa.DISPONIVEL) {
            throw new RegraNegocioException("Bolsa não está disponível");
        }

        if (bolsaSangue.getDataValidade().isBefore(LocalDate.now())) {
            throw new RegraNegocioException("Bolsa vencida");
        }
        if (!aboCompativel(bolsaSangue.getAbo(), paciente.getAbo())) {
            throw new RegraNegocioException("Incompatibilidade ABO");
        }

        if (!rhCompativel(bolsaSangue.getRh(), paciente.getFatorRh())) {
            throw new RegraNegocioException("Incompatibilidade RH");
        }

        Transfusao transfusao = new Transfusao();
        transfusao.setPaciente(paciente);
        transfusao.setBolsaSangue(bolsaSangue);
        transfusao.setDataTransfusao(LocalDateTime.now());

        bolsaSangue.setStatus(StatusBolsa.UTILIZADA);

        transfusaoRepository.save(transfusao);
        bolsaSangueRepository.save(bolsaSangue);
    }


    private boolean aboCompativel (TipoABO doador, TipoABO receptor) {

        if (doador == TipoABO.O) return true;

        if (doador == receptor) return true;

        if (doador == TipoABO.A && receptor == TipoABO.AB) return true;

        if (doador == TipoABO.B && receptor == TipoABO.AB) return true;

        return false;
    }
    private boolean rhCompativel(FatorRh doador, FatorRh receptor) {

        if (doador == FatorRh.NEGATIVO) return true;

        return doador == receptor;
    }


    public List<TransfusaoResponseDTO> buscarTodos() {
        return transfusaoRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    private TransfusaoResponseDTO toDTO(Transfusao t) {
        return new TransfusaoResponseDTO(
                t.getId(),
                t.getPaciente().getNome(),
                t.getPaciente().getAbo() + "" + t.getPaciente().getFatorRh(),
                t.getBolsaSangue().getNumeroBolsa(),
                t.getDataTransfusao()
        );
    }

    public void excluirTransfusao(Long id) {

        if (!transfusaoRepository.existsById(id)) {
            throw new RuntimeException("Transfusão não encontrada");
        }

        transfusaoRepository.deleteById(id);
    }
}

