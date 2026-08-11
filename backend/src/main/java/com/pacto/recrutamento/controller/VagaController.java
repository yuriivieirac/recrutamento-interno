package com.pacto.recrutamento.controller;

import com.pacto.recrutamento.dto.VagaRequestDTO;
import com.pacto.recrutamento.dto.VagaResponseDTO;
import com.pacto.recrutamento.entity.Vaga;
import com.pacto.recrutamento.service.VagaService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vagas")
@CrossOrigin(origins = "http://localhost:4200")
public class VagaController {

    private final VagaService vagaService;

    public VagaController(VagaService vagaService) {
        this.vagaService = vagaService;
    }

    @GetMapping
    public List<VagaResponseDTO> listar() {
        return vagaService.listarTodas()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @GetMapping("/{id}")
    public VagaResponseDTO buscarPorId(@PathVariable Long id) {
        return toDTO(vagaService.buscarPorId(id));
    }

    @PostMapping
    public VagaResponseDTO criar(@Valid @RequestBody VagaRequestDTO dto) {

        Vaga vaga = new Vaga();

        vaga.setTitulo(dto.titulo());
        vaga.setDescricao(dto.descricao());
        vaga.setRequisitos(dto.requisitos());
        vaga.setDepartamento(dto.departamento());

        return toDTO(vagaService.criar(vaga));
    }

    @PutMapping("/{id}")
    public VagaResponseDTO atualizar(
            @PathVariable Long id,
            @Valid @RequestBody VagaRequestDTO dto) {

        Vaga vaga = new Vaga();

        vaga.setTitulo(dto.titulo());
        vaga.setDescricao(dto.descricao());
        vaga.setRequisitos(dto.requisitos());
        vaga.setDepartamento(dto.departamento());

        return toDTO(vagaService.atualizar(id, vaga));
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        vagaService.excluir(id);
    }

    private VagaResponseDTO toDTO(Vaga vaga) {
        return new VagaResponseDTO(
                vaga.getId(),
                vaga.getTitulo(),
                vaga.getDescricao(),
                vaga.getRequisitos(),
                vaga.getDepartamento(),
                vaga.getStatus(),
                vaga.getDataCriacao()
        );
    }
}