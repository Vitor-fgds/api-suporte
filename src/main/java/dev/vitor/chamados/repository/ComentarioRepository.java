package dev.vitor.chamados.repository;

import dev.vitor.chamados.model.Comentario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ComentarioRepository extends JpaRepository<Comentario, Long> {

    // Método para retornar todos os comentários de determinado chamado
    List<Comentario> findByChamadoId(Long chamadoId);

    // Retornar os comentários de um chamado ordenado pelas datas de criação
    List<Comentario> findByChamadoIdOrderByDataCriacaoAsc(Long chamadoId);
}
