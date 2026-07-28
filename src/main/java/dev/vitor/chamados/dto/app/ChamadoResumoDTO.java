package dev.vitor.chamados.dto.app;

import dev.vitor.chamados.model.PrioridadeChamado;
import dev.vitor.chamados.model.StatusChamado;

import java.time.LocalDateTime;

public record ChamadoResumoDTO(
        Long id,
        String titulo,
        StatusChamado status,
        PrioridadeChamado prioridade,
        LocalDateTime dataAbertura
) {}
