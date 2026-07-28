package dev.vitor.chamados.repository;

import dev.vitor.chamados.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UsuarioRepository extends JpaRepository<Usuario, UUID> {

    // Método para retornar usuário de acordo com o login (email), será utilizada na implementação de
    // UserDetailsService, uma interface que exige o método que permite o retorno de um usuário durante o login

    Usuario findByEmail(String email);

    // Query utilizada para regras de negócio no service
    boolean existsByEmail(String email);

}
