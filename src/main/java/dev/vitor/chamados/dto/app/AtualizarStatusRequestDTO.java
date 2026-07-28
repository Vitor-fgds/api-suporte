package dev.vitor.chamados.dto.app;

import dev.vitor.chamados.model.StatusChamado;
import jakarta.validation.constraints.NotNull;

public record AtualizarStatusRequestDTO(
        @NotNull(message = "Status é obrigatório")
        StatusChamado status
) {}
