package dev.vitor.chamados.controller.app;

import dev.vitor.chamados.dto.app.ComentarioRequestDTO;
import dev.vitor.chamados.dto.app.ComentarioResponseDTO;
import dev.vitor.chamados.model.Usuario;
import dev.vitor.chamados.service.app.ComentarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chamados/{chamadoId}/comentarios")
public class ComentarioController {
    private final ComentarioService comentarioService;
    public ComentarioController(ComentarioService comentarioService) {
        this.comentarioService = comentarioService;
    }
    @PostMapping
    public ResponseEntity<ComentarioResponseDTO> adicionar(@PathVariable Long chamadoId,
                                                           @Valid @RequestBody ComentarioRequestDTO dto,
                                                           @AuthenticationPrincipal Usuario usuarioLogado) {
        var comentario = comentarioService.adicionar(chamadoId, dto, usuarioLogado);
        return ResponseEntity.status(HttpStatus.CREATED).body(comentario);
    }
    @GetMapping
    public ResponseEntity<List<ComentarioResponseDTO>> listar(@PathVariable Long chamadoId,
                                                              @AuthenticationPrincipal Usuario usuarioLogado) {
        return ResponseEntity.ok(comentarioService.listar(chamadoId, usuarioLogado));
    }
}
