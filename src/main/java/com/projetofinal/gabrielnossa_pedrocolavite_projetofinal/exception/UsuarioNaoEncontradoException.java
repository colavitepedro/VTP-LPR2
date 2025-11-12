package com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.exception;

public class UsuarioNaoEncontradoException extends RegraNegocioException {
    
    public UsuarioNaoEncontradoException(String email) {
        super("Usuário não encontrado: " + email);
    }
}
