package dev.vitor.chamados.service.app;

import dev.vitor.chamados.dto.app.ComentarioRequestDTO;
import dev.vitor.chamados.dto.app.ComentarioResponseDTO;
import dev.vitor.chamados.exception.AcessoNegadoException;
import dev.vitor.chamados.exception.EntidadeNaoEncontradaException;
import dev.vitor.chamados.model.Chamado;
import dev.vitor.chamados.model.Comentario;
import dev.vitor.chamados.model.Role;
import dev.vitor.chamados.model.Usuario;
import dev.vitor.chamados.repository.ChamadoRepository;
import dev.vitor.chamados.repository.ComentarioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ComentarioService {

    private final ComentarioRepository comentarioRepository;
    private final ChamadoRepository chamadoRepository;

    public ComentarioService(ComentarioRepository comentarioRepository,
                             ChamadoRepository chamadoRepository) {
        this.comentarioRepository = comentarioRepository;
        this.chamadoRepository = chamadoRepository;
    }

    private void validarAcesso(Chamado chamado, Usuario usuarioLogado) {
        boolean ehDono = chamado.getUsuario().getId().equals(usuarioLogado.getId());
        boolean ehAdmin = usuarioLogado.getRole() == Role.ADMIN;
        if (!ehDono && !ehAdmin) {
            throw new AcessoNegadoException("Você não tem permissão para comentar neste chamado");
        }
    }
    private ComentarioResponseDTO toResponseDTO(Comentario c) {
        return new ComentarioResponseDTO(c.getId(), c.getTexto(),
                c.getAutor().getNome(), c.getDataCriacao());
    }

    public ComentarioResponseDTO adicionar(Long chamadoId, ComentarioRequestDTO dto, Usuario autor) {
        Chamado chamado = chamadoRepository.findById(chamadoId)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Chamado não encontrado"));

        validarAcesso(chamado, autor);
        Comentario comentario = new Comentario();
        comentario.setTexto(dto.texto());
        comentario.setChamado(chamado);
        comentario.setAutor(autor);
        comentario.setDataCriacao(LocalDateTime.now());
        comentarioRepository.save(comentario);
        return toResponseDTO(comentario);
    }
    public List<ComentarioResponseDTO> listar(Long chamadoId, Usuario usuarioLogado) {
        Chamado chamado = chamadoRepository.findById(chamadoId)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Chamado não encontrado"));

        validarAcesso(chamado, usuarioLogado);
        return comentarioRepository.findByChamadoIdOrderByDataCriacaoAsc(chamadoId)
                .stream().map(this::toResponseDTO).toList();
    }
}