package com.pacto.recrutamento.repository;

import com.pacto.recrutamento.entity.Vaga;
import com.pacto.recrutamento.enums.StatusVaga;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VagaRepository extends JpaRepository<Vaga, Long> {

    List<Vaga> findByStatus(StatusVaga status);

}
