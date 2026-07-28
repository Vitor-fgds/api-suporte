package dev.vitor.chamados.service.app;

import dev.vitor.chamados.dto.app.*;
import dev.vitor.chamados.exception.AcessoNegadoException;
import dev.vitor.chamados.exception.EntidadeNaoEncontradaException;
import dev.vitor.chamados.exception.RegraDeNegocioException;
import dev.vitor.chamados.model.Chamado;
import dev.vitor.chamados.model.Role;
import dev.vitor.chamados.model.StatusChamado;
import dev.vitor.chamados.model.Usuario;
import dev.vitor.chamados.repository.ChamadoRepository;
import dev.vitor.chamados.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ChamadoService {
    private final ChamadoRepository chamadoRepository;
    private final UsuarioRepository usuarioRepository;
    public ChamadoService(ChamadoRepository chamadoRepository, UsuarioRepository usuarioRepository) {
        this.chamadoRepository = chamadoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    private Chamado buscarOuLancar(Long id) {
        return chamadoRepository.findById(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Chamado não encontrado"));
    }
    private void validarAcesso(Chamado chamado, Usuario usuarioLogado) {
        boolean ehDono = chamado.getUsuario().getId().equals(usuarioLogado.getId());
        boolean ehAdmin = usuarioLogado.getRole() == Role.ADMIN;
        if (!ehDono && !ehAdmin) {
            throw new AcessoNegadoException("Você não tem permissão para acessar este chamado");
        }
    }
    private ChamadoResponseDTO toResponseDTO(Chamado c) {
        return new ChamadoResponseDTO(
                c.getId(), c.getTitulo(), c.getDescricao(), c.getStatus(), c.getPrioridade(),
                c.getUsuario().getNome(),
                c.getResponsavel() != null ? c.getResponsavel().getNome() : null,
                c.getDataAbertura(), c.getDataFechamento()
        );
    }
    private ChamadoResumoDTO toResumoDTO(Chamado c) {
        return new ChamadoResumoDTO(c.getId(), c.getTitulo(), c.getStatus(), c.getPrioridade(), c.getDataAbertura());
    }

    // O dono é sempre quem está logado
    public ChamadoResponseDTO abrir(ChamadoRequestDTO dto, Usuario usuarioLogado) {
        Chamado chamado = new Chamado();
        chamado.setTitulo(dto.titulo());
        chamado.setDescricao(dto.descricao());
        chamado.setPrioridade(dto.prioridade());
        chamado.setStatus(StatusChamado.ABERTO);
        chamado.setUsuario(usuarioLogado);
        chamado.setDataAbertura(LocalDateTime.now());
        chamadoRepository.save(chamado);
        return toResponseDTO(chamado);
    }
    // ownership aplicado na listagem: admin vê tudo, cliente só os próprios
    public List<ChamadoResumoDTO> listar(Usuario usuarioLogado) {
        List<Chamado> chamados = usuarioLogado.getRole() == Role.ADMIN
                ? chamadoRepository.findAll()
                :
                chamadoRepository.findByUsuarioIdOrderByDataAberturaDesc(usuarioLogado.getId());
        return chamados.stream().map(this::toResumoDTO).toList();
    }
    // busca por id, com ownership checado
    public ChamadoResponseDTO buscarPorId(Long id, Usuario usuarioLogado) {
        Chamado chamado = buscarOuLancar(id);
        validarAcesso(chamado, usuarioLogado);
        return toResponseDTO(chamado);
    }

    // A regra de negócio "não reabrir chamado fechado" mora aqui.
    public ChamadoResponseDTO atualizarStatus(Long id, AtualizarStatusRequestDTO dto) {
        Chamado chamado = buscarOuLancar(id);
        if (chamado.getStatus() == StatusChamado.FECHADO) {
            throw new RegraDeNegocioException("Não é possível alterar o status de um chamado já fechado");
        }
        chamado.setStatus(dto.status());
        if (dto.status() == StatusChamado.FECHADO) {
            chamado.setDataFechamento(LocalDateTime.now());
        }
        chamadoRepository.save(chamado);
        return toResponseDTO(chamado);
    }
    // exclusivo ADMIN
    public ChamadoResponseDTO atribuirResponsavel(Long id, AtribuirResponsavelRequestDTO
            dto) {
        Chamado chamado = buscarOuLancar(id);
        Usuario responsavel = usuarioRepository.findById(dto.responsavelId())
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Usuário responsável não encontrado"));

        if (responsavel.getRole() != Role.ADMIN) {
            throw new RegraDeNegocioException("Apenas um ADMIN pode ser responsável por um chamado");
        }

        chamado.setResponsavel(responsavel);
        chamadoRepository.save(chamado);
        return toResponseDTO(chamado);
    }
}
