package dev.vitor.chamados.controller.app;

import dev.vitor.chamados.dto.app.*;
import dev.vitor.chamados.model.Usuario;
import dev.vitor.chamados.service.app.ChamadoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chamados")
public class ChamadoController {
    private final ChamadoService chamadoService;
    public ChamadoController(ChamadoService chamadoService) {
        this.chamadoService = chamadoService;
    }
    @PostMapping
    public ResponseEntity<ChamadoResponseDTO> abrir(@Valid @RequestBody
                                                        ChamadoRequestDTO dto,
                                                    @AuthenticationPrincipal Usuario usuarioLogado) {
        var chamado = chamadoService.abrir(dto, usuarioLogado);
        return ResponseEntity.status(HttpStatus.CREATED).body(chamado);
    }
    @GetMapping
    public ResponseEntity<List<ChamadoResumoDTO>> listar(@AuthenticationPrincipal
                                                         Usuario usuarioLogado) {
        return ResponseEntity.ok(chamadoService.listar(usuarioLogado));
    }
    @GetMapping("/{id}")
    public ResponseEntity<ChamadoResponseDTO> buscarPorId(@PathVariable Long id,
                                                          @AuthenticationPrincipal Usuario usuarioLogado) {
        return ResponseEntity.ok(chamadoService.buscarPorId(id, usuarioLogado));
    }
    @PatchMapping("/{id}/status")
    public ResponseEntity<ChamadoResponseDTO> atualizarStatus(@PathVariable Long id,
                                                              @Valid @RequestBody AtualizarStatusRequestDTO dto) {
        return ResponseEntity.ok(chamadoService.atualizarStatus(id, dto));
    }
    @PatchMapping("/{id}/responsavel")
    public ResponseEntity<ChamadoResponseDTO> atribuirResponsavel(@PathVariable Long id,
                                                                  @Valid @RequestBody AtribuirResponsavelRequestDTO dto) {
        return ResponseEntity.ok(chamadoService.atribuirResponsavel(id, dto));
    }
}
