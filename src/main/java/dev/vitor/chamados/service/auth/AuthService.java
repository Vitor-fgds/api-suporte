package dev.vitor.chamados.service.auth;

import dev.vitor.chamados.dto.auth.RegistroRequestDTO;
import dev.vitor.chamados.exception.RegraDeNegocioException;
import dev.vitor.chamados.model.Role;
import dev.vitor.chamados.model.Usuario;
import dev.vitor.chamados.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
// Service que implementa a lógica de registro de usuários
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Só é possível registrar clientes pelo endpoint
    public void registrar(RegistroRequestDTO dto){
        if(usuarioRepository.existsByEmail(dto.email())){
            throw new RegraDeNegocioException("Já existe um usuário cadastrado com este email!");
        }

        String senhaCriptografada = this.passwordEncoder.encode(dto.senha());
        Usuario novoUsuario = new Usuario(dto.nome(), dto.email(), senhaCriptografada, Role.CLIENTE);

        this.usuarioRepository.save(novoUsuario);
    }
}
