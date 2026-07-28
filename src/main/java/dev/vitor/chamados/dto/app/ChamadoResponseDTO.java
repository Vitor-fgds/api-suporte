package dev.vitor.chamados.dto.app;

import dev.vitor.chamados.model.PrioridadeChamado;
import dev.vitor.chamados.model.StatusChamado;

import java.time.LocalDateTime;

public record ChamadoResponseDTO(
        Long id,
        String titulo,
        String descricao,
        StatusChamado status,
        PrioridadeChamado prioridade,
        String usuarioNome,
        String responsavelNome,
        LocalDateTime dataAbertura,
        LocalDateTime dataFechamento
) {}