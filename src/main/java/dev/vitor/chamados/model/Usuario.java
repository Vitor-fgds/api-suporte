package dev.vitor.chamados.model;

import jakarta.persistence.*;
import lombok.*;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "usuarios")
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Usuario implements UserDetails {
    @Id
    @GeneratedValue (strategy = GenerationType.UUID)
    private UUID id;

    @Column
    private String nome;

    @Column
    private String email;

    @Column
    private String senha;

    @Enumerated(EnumType.STRING)
    @Column
    private Role role;

    public Usuario(String nome, String email, String senha, Role role) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.role = role;
    }

    @Override
    // Método para retornar a autoridade do usuário
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Caso o usuário seja ADMIN, ganha permissão de ADMIN e de Cliente
        if(this.role == Role.ADMIN){
            return List.of(
                    new SimpleGrantedAuthority("ROLE_ADMIN"),
                    new SimpleGrantedAuthority("ROLE_CLIENTE")
            );
        }

        // Caso contrário, usuário ganha permissão apenas de cliente
        return List.of(new SimpleGrantedAuthority("ROLE_CLIENTE"));
    }


    // Método para retornar a senha (hasheada)
    @Override
    public @Nullable String getPassword() {
        return this.senha;
    }

    // Método para retornar o login (no nosso caso, o email)
    @Override
    public String getUsername() {
        return this.email;
    }


    // Métodos mais complexos, relacionados ao estado e ciclo de vida da conta (Expirado, Bloqueado, entre outros)
    // Retorna true, pois não serão utilizados tais verificações nessa aplicação

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
