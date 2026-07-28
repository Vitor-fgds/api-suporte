package dev.vitor.chamados.exception;

// Lançada quando uma ação viola uma regra de negócio da aplicação
public class RegraDeNegocioException extends RuntimeException {
    public RegraDeNegocioException(String message) {
        super(message);
    }
}
