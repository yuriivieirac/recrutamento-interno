package com.pacto.recrutamento.entity;

import com.pacto.recrutamento.enums.UserRole;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "usuarios")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(nullable = false, unique = true, length = 200)
    private String email;

    @Column(nullable = false)
    private String senha;

    @Column(length = 100)
    private String cargo;

    private Integer tempoEmpresa;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private UserRole role;

}
