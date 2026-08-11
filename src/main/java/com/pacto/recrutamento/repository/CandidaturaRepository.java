package com.pacto.recrutamento.repository;

import com.pacto.recrutamento.entity.Candidatura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CandidaturaRepository extends JpaRepository<Candidatura, Long> {

    boolean existsByUsuarioIdAndVagaId(Long usuarioId, Long vagaId);

    List<Candidatura> findByUsuarioIdOrderByDataCandidaturaDesc(Long usuarioId);

    List<Candidatura> findByVagaIdOrderByDataCandidaturaDesc(Long vagaId);
}