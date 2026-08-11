package com.pacto.recrutamento.service;

import com.pacto.recrutamento.entity.Usuario;
import com.pacto.recrutamento.enums.UserRole;
import com.pacto.recrutamento.exception.ExceptionNegocio;
import com.pacto.recrutamento.exception.ResourceNotFoundException;
import com.pacto.recrutamento.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Usuario> listarTodos(){
        return usuarioRepository.findAll();
    }

    public Usuario buscarPorId(Long id){
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado!"));
    }

    public Usuario buscarPorEmail(String email){
        return usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado!"));
    }

    public Usuario criar(Usuario usuario){

        if (usuarioRepository.existsByEmail(usuario.getEmail())) {
            throw new ExceptionNegocio("Email já cadastrado!");
        }
        usuario.setId(null);

        if(usuario.getRole() == null) {
            usuario.setRole(UserRole.USER);
        }

        usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));

        return usuarioRepository.save(usuario);
    }
}
