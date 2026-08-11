package com.pacto.recrutamento.service;

import com.pacto.recrutamento.entity.Vaga;
import com.pacto.recrutamento.enums.StatusVaga;
import com.pacto.recrutamento.exception.ResourceNotFoundException;
import com.pacto.recrutamento.repository.VagaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class VagaService {

    private final VagaRepository vagaRepository;

    public VagaService(VagaRepository vagaRepository) {
        this.vagaRepository = vagaRepository;
    }

    public List<Vaga> listarTodas(){
        return vagaRepository.findAll();
    }

    public List<Vaga> listarAbertas(){
        return vagaRepository.findByStatus(StatusVaga.ABERTA);
    }

    public Vaga buscarPorId(Long id){
        return vagaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vaga não encontrada!"));
    }

    public Vaga criar(Vaga vaga){
        vaga.setId(null);
        vaga.setStatus(StatusVaga.ABERTA);
        vaga.setDataCriacao(LocalDateTime.now());

        return vagaRepository.save(vaga);
    }

    public Vaga atualizar(Long id, Vaga dados){
        Vaga vaga = buscarPorId(id);

        vaga.setTitulo(dados.getTitulo());
        vaga.setDescricao(dados.getDescricao());
        vaga.setRequisitos(dados.getRequisitos());
        vaga.setDepartamento(dados.getDepartamento());
        vaga.setStatus(dados.getStatus());

        return vagaRepository.save(vaga);
    }

    public void excluir(Long id){
        Vaga vaga = buscarPorId(id);
        vagaRepository.delete(vaga);
    }

}
