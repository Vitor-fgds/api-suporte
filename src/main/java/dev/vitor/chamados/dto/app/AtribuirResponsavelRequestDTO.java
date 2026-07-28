package dev.vitor.chamados.dto.app;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record AtribuirResponsavelRequestDTO(
        @NotNull(message = "Id do responsável é obrigatório")
        UUID responsavelId
) {}
