package com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.exception;

public class AutenticacaoException extends RegraNegocioException {
    
    public AutenticacaoException() {
        super("Email ou senha inválidos.");
    }
    
    public AutenticacaoException(String mensagem) {
        super(mensagem);
    }
}
