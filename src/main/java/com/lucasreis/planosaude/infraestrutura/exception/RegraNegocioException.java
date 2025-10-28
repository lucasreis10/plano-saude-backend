package com.lucasreis.planosaude.infraestrutura.exception;

/**
 * Exceção lançada quando uma regra de negócio é violada
 */
public class RegraNegocioException extends RuntimeException {

    public RegraNegocioException(String mensagem) {
        super(mensagem);
    }

    public RegraNegocioException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}

