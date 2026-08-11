package com.pacto.recrutamento.controller;

import com.pacto.recrutamento.dto.AtualizarStatusCandidaturaDTO;
import com.pacto.recrutamento.dto.CandidaturaRequestDTO;
import com.pacto.recrutamento.dto.CandidaturaResponseDTO;
import com.pacto.recrutamento.entity.Candidatura;
import com.pacto.recrutamento.service.CandidaturaService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/candidaturas")
public class CandidaturaController {

    private final CandidaturaService candidaturaService;

    public CandidaturaController(CandidaturaService candidaturaService) {
        this.candidaturaService = candidaturaService;
    }

    @PostMapping
    public CandidaturaResponseDTO candidatar(
            @Valid @RequestBody CandidaturaRequestDTO dto) {

        Candidatura candidatura = candidaturaService.candidatar(
                dto.usuarioId(),
                dto.vagaId()
        );

        return toDTO(candidatura);
    }

    @GetMapping("/usuario/{usuarioId}")
    public List<CandidaturaResponseDTO> listarPorUsuario(
            @PathVariable Long usuarioId) {

        return candidaturaService.listarPorUsuario(usuarioId)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @GetMapping("/vaga/{vagaId}")
    public List<CandidaturaResponseDTO> listarPorVaga(
            @PathVariable Long vagaId) {

        return candidaturaService.listarPorVaga(vagaId)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @PutMapping("/{id}/status")
    public CandidaturaResponseDTO atualizarStatus(
            @PathVariable Long id,
            @Valid @RequestBody AtualizarStatusCandidaturaDTO dto) {

        Candidatura candidatura = candidaturaService.atualizarStatus(
                id,
                dto.status(),
                dto.feedback()
        );

        return toDTO(candidatura);
    }

    private CandidaturaResponseDTO toDTO(Candidatura candidatura) {
        return new CandidaturaResponseDTO(
                candidatura.getId(),
                candidatura.getUsuario().getId(),
                candidatura.getUsuario().getNome(),
                candidatura.getVaga().getId(),
                candidatura.getVaga().getTitulo(),
                candidatura.getStatus(),
                candidatura.getDataCandidatura(),
                candidatura.getFeedback()
        );
    }
}