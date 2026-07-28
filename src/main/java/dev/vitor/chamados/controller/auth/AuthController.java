package dev.vitor.chamados.controller.auth;

import dev.vitor.chamados.dto.auth.LoginRequestDTO;
import dev.vitor.chamados.dto.auth.RegistroRequestDTO;
import dev.vitor.chamados.dto.auth.TokenResponseDTO;
import dev.vitor.chamados.model.Usuario;
import dev.vitor.chamados.service.auth.AuthService;
import dev.vitor.chamados.service.auth.TokenService;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;

    public AuthController(AuthService authService, AuthenticationManager authenticationManager, TokenService tokenService) {
        this.authService = authService;
        this.authenticationManager = authenticationManager;
        this.tokenService = tokenService;
    }

    @PostMapping("/registrar")
    public ResponseEntity<Void> registrar(@Valid @RequestBody RegistroRequestDTO dto){
        this.authService.registrar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/login")
    public ResponseEntity<TokenResponseDTO> login(@Valid @RequestBody LoginRequestDTO dto) {
        var credenciais = new UsernamePasswordAuthenticationToken(dto.email(), dto.senha());

        try {
            var autenticacao = this.authenticationManager.authenticate(credenciais);

            Usuario usuarioAutenticado = (Usuario) autenticacao.getPrincipal();
            String token = tokenService.gerarToken(usuarioAutenticado);

            return ResponseEntity.ok(new TokenResponseDTO(token));
        } catch (AuthenticationException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }
}
