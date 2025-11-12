package com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.service;

import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.exception.AutenticacaoException;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.exception.RegraNegocioException;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.exception.UsuarioNaoEncontradoException;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.exception.ValidacaoException;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.model.Usuario;

import java.util.HashMap;
import java.util.Map;

public class UsuarioService {
    private Map<String, Usuario> usuarios;
    private Long proximoId;

    public UsuarioService() {
        this.usuarios = new HashMap<>();
        this.proximoId = 1L;
        
        try {
            cadastrarUsuario("Administrador", "admin", "1234");
        } catch (RegraNegocioException e) {

        }
    }

    public Usuario cadastrarUsuario(String nome, String email, String senha) throws RegraNegocioException {
        validarDadosCadastro(nome, email, senha);
        
        if (usuarios.containsKey(email)) {
            throw new ValidacaoException("Email já cadastrado no sistema.");
        }
        
        Usuario novoUsuario = new Usuario(proximoId++, nome, email, senha);
        usuarios.put(email, novoUsuario);
        
        return novoUsuario;
    }

    public Usuario autenticar(String email, String senha) throws AutenticacaoException {
        if (email == null || email.trim().isEmpty() || senha == null || senha.trim().isEmpty()) {
            throw new AutenticacaoException("Email e senha são obrigatórios.");
        }
        
        Usuario usuario = usuarios.get(email);
        
        if (usuario == null || !usuario.getSenha().equals(senha)) {
            throw new AutenticacaoException();
        }
        
        return usuario;
    }

    public Usuario buscarPorEmail(String email) throws UsuarioNaoEncontradoException {
        Usuario usuario = usuarios.get(email);
        
        if (usuario == null) {
            throw new UsuarioNaoEncontradoException(email);
        }
        
        return usuario;
    }

    public void validarDadosCadastro(String nome, String email, String senha) throws ValidacaoException {
        if (nome == null || nome.trim().isEmpty()) {
            throw new ValidacaoException("Nome é obrigatório.");
        }
        
        if (nome.length() < 3) {
            throw new ValidacaoException("Nome deve ter no mínimo 3 caracteres.");
        }
        
        if (email == null || email.trim().isEmpty()) {
            throw new ValidacaoException("Email é obrigatório.");
        }
        
        if (!email.equals("admin") && !email.contains("@")) {
            throw new ValidacaoException("Email inválido.");
        }
        
        if (senha == null || senha.trim().isEmpty()) {
            throw new ValidacaoException("Senha é obrigatória.");
        }
        
        if (!email.equals("admin") && senha.length() < 6) {
            throw new ValidacaoException("Senha deve ter no mínimo 6 caracteres.");
        }
    }

    public void atualizarUsuario(Usuario usuario) throws ValidacaoException {
        if (usuario == null) {
            throw new ValidacaoException("Usuário não pode ser nulo.");
        }
        
        validarDadosCadastro(usuario.getNome(), usuario.getEmail(), usuario.getSenha());
        usuarios.put(usuario.getEmail(), usuario);
    }

    public Map<String, Usuario> listarTodos() {
        return new HashMap<>(usuarios);
    }

    public boolean emailExiste(String email) {
        return usuarios.containsKey(email);
    }
}
