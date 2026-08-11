package com.pacto.recrutamento.controller;

import com.pacto.recrutamento.dto.UsuarioRequestDTO;
import com.pacto.recrutamento.dto.UsuarioResponseDTO;
import com.pacto.recrutamento.entity.Usuario;
import com.pacto.recrutamento.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public List<UsuarioResponseDTO> listar() {
        return usuarioService.listarTodos()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @GetMapping("/{id}")
    public UsuarioResponseDTO buscarPorId(@PathVariable Long id) {
        return toDTO(usuarioService.buscarPorId(id));
    }

    @PostMapping
    public UsuarioResponseDTO criar(
            @Valid @RequestBody UsuarioRequestDTO dto) {

        Usuario usuario = new Usuario();

        usuario.setNome(dto.nome());
        usuario.setEmail(dto.email());
        usuario.setSenha(dto.senha());
        usuario.setCargo(dto.cargo());
        usuario.setTempoEmpresa(dto.tempoEmpresa());

        return toDTO(usuarioService.criar(usuario));
    }

    private UsuarioResponseDTO toDTO(Usuario usuario) {
        return new UsuarioResponseDTO(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getCargo(),
                usuario.getTempoEmpresa(),
                usuario.getRole()
        );
    }
}