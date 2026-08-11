package com.pacto.recrutamento.entity;

import com.pacto.recrutamento.enums.StatusCandidatura;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "candidaturas")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Candidatura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "vaga_id", nullable = false)
    private Vaga vaga;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusCandidatura status;

    @Column(nullable = false)
    private LocalDateTime dataCandidatura;

    @Column(columnDefinition = "TEXT")
    private String feedback;

}
