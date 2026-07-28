package dev.vitor.chamados.repository;

import dev.vitor.chamados.model.Chamado;
import dev.vitor.chamados.model.StatusChamado;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ChamadoRepository extends JpaRepository<Chamado, Long> {

    // Métodos para retornar, respectivamente, todos os chamados de um usuário ou atendidos por determinado responsável
    List<Chamado> findByUsuarioId(UUID usuarioId);
    List<Chamado> findByResponsavelId(UUID responsavelId);

    List<Chamado> findByUsuarioIdOrderByDataAberturaDesc(UUID usuarioId);

    List<Chamado> findByResponsavelIsNullAndStatus(StatusChamado statusChamado);
}
