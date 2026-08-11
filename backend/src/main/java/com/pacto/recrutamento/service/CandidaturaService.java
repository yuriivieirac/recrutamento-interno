package com.pacto.recrutamento.service;

import com.pacto.recrutamento.entity.Candidatura;
import com.pacto.recrutamento.entity.Usuario;
import com.pacto.recrutamento.entity.Vaga;
import com.pacto.recrutamento.enums.StatusCandidatura;
import com.pacto.recrutamento.enums.StatusVaga;
import com.pacto.recrutamento.exception.ExceptionNegocio;
import com.pacto.recrutamento.exception.ResourceNotFoundException;
import com.pacto.recrutamento.repository.CandidaturaRepository;
import com.pacto.recrutamento.repository.UsuarioRepository;
import com.pacto.recrutamento.repository.VagaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CandidaturaService {

    private final CandidaturaRepository candidaturaRepository;
    private final UsuarioRepository usuarioRepository;
    private final VagaRepository vagaRepository;

    public CandidaturaService(
            CandidaturaRepository candidaturaRepository,
            UsuarioRepository usuarioRepository,
            VagaRepository vagaRepository
    ) {
        this.candidaturaRepository = candidaturaRepository;
        this.usuarioRepository = usuarioRepository;
        this.vagaRepository = vagaRepository;
    }

    public Candidatura candidatar(Long usuarioId, Long vagaId) {

        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado!"));

        Vaga vaga = vagaRepository.findById(vagaId)
                .orElseThrow(() -> new ResourceNotFoundException("Vaga não encontrada!"));

        if (vaga.getStatus() != StatusVaga.ABERTA) {
            throw new ExceptionNegocio("Não é possível se candidatar a uma vaga fechada!");
        }

        // Impede múltiplas candidaturas do mesmo usuário para a mesma vaga.
        if (candidaturaRepository.existsByUsuarioIdAndVagaId(usuarioId, vagaId)) {
            throw new ExceptionNegocio("Usuário já se candidatou a esta vaga!");
        }

        Candidatura candidatura = Candidatura.builder()
                .usuario(usuario)
                .vaga(vaga)
                /*Toda nova candidatura inicia em análise e só pode ter seu status alterado posteriormente pelo responsável pela vaga. */
                .status(StatusCandidatura.EM_ANALISE)
                .dataCandidatura(LocalDateTime.now())
                .build();

        return candidaturaRepository.save(candidatura);
    }

    public List<Candidatura> listarPorUsuario(Long usuarioId) {
        return candidaturaRepository
                .findByUsuarioIdOrderByDataCandidaturaDesc(usuarioId);
    }

    public List<Candidatura> listarPorVaga(Long vagaId) {
        return candidaturaRepository
                .findByVagaIdOrderByDataCandidaturaDesc(vagaId);
    }

    public Candidatura buscarPorId(Long id) {
        return candidaturaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Candidatura não encontrada!"));
    }

    public Candidatura atualizarStatus(
            Long id,
            StatusCandidatura novoStatus,
            String feedback
    ) {

        Candidatura candidatura = buscarPorId(id);

        candidatura.setStatus(novoStatus);
        candidatura.setFeedback(feedback);

        return candidaturaRepository.save(candidatura);
    }
}