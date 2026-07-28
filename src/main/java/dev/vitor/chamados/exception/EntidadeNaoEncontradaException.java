package dev.vitor.chamados.exception;

// Lançada quando uma entidade buscada por id não existe
public class EntidadeNaoEncontradaException extends RuntimeException {
    public EntidadeNaoEncontradaException(String message) {
        super(message);
    }
}
