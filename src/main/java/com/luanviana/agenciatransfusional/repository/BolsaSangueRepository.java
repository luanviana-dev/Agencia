package com.luanviana.agenciatransfusional.repository;

import com.luanviana.agenciatransfusional.domain.entity.BolsaSangue;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface BolsaSangueRepository extends JpaRepository<BolsaSangue, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT b FROM BolsaSangue b WHERE b.id = :id")
    Optional<BolsaSangue> findByIdForUpdate(@Param("id")Long id);

}
