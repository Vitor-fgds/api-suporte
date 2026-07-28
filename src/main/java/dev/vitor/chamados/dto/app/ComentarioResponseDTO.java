package dev.vitor.chamados.dto.app;

import java.time.LocalDateTime;

public record ComentarioResponseDTO(
        Long id,
        String texto,
        String autorNome,
        LocalDateTime dataCriacao
) {}
