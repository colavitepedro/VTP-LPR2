package com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.exception;

public class RegraNegocioException extends Exception {
    
    public RegraNegocioException(String mensagem) {
        super(mensagem);
    }
    
    public RegraNegocioException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
