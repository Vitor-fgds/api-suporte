package dev.vitor.chamados.dto.app;

import jakarta.validation.constraints.NotBlank;

public record ComentarioRequestDTO(
        @NotBlank(message = "Texto é obrigatório")
        String texto
) {}
