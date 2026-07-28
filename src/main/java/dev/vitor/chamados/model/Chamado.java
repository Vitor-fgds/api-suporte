package dev.vitor.chamados.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
@Entity
@Table(name = "chamados")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Chamado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String titulo;

    @Column
    private String descricao;

    @Enumerated(EnumType.STRING)
    @Column
    private StatusChamado status;

    @Enumerated(EnumType.STRING)
    @Column
    private PrioridadeChamado prioridade;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "responsavel_id")
    private Usuario responsavel;

    @Column
    private LocalDateTime dataAbertura;

    @Column
    private LocalDateTime dataFechamento;
}
