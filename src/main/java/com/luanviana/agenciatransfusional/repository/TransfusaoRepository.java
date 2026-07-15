package com.luanviana.agenciatransfusional.repository;

import com.luanviana.agenciatransfusional.domain.entity.Transfusao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransfusaoRepository  extends JpaRepository<Transfusao,Long> {
}
