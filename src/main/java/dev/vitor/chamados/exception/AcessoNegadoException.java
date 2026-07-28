package dev.vitor.chamados.exception;

// Lançada quando o usuário logado não tem permissão para acessar o recurso
public class AcessoNegadoException extends RuntimeException {
    public AcessoNegadoException(String message) {
        super(message);
    }
}
