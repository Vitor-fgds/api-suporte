package dev.vitor.chamados.dto.app;

import dev.vitor.chamados.model.PrioridadeChamado;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ChamadoRequestDTO(
        @NotBlank(message = "Título é obrigatório")
        String titulo,
        @NotBlank(message = "Descrição é obrigatória")
        String descricao,
        @NotNull(message = "Prioridade é obrigatória")
        PrioridadeChamado prioridade
) {}
