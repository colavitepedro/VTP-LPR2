package com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.service;

import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.exception.AutenticacaoException;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.exception.RegraNegocioException;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.exception.UsuarioNaoEncontradoException;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.exception.ValidacaoException;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.model.Usuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UsuarioServiceTest {
    
    private UsuarioService usuarioService;
    
    @BeforeEach
    public void setUp() {
        usuarioService = new UsuarioService();
    }
    

    @Test
    public void testCadastrarUsuarioComSucesso() throws RegraNegocioException {
        String nome = "João Silva";
        String email = "joao@teste.com";
        String senha = "senha123";
        
        Usuario usuario = usuarioService.cadastrarUsuario(nome, email, senha);
        
        assertNotNull(usuario);
        assertEquals(nome, usuario.getNome());
        assertEquals(email, usuario.getEmail());
        assertEquals(senha, usuario.getSenha());
    }
    

    @Test
    public void testValidarNomeVazio() {
        String nomeVazio = "";
        String email = "teste@email.com";
        String senha = "senha123";
        
        assertThrows(ValidacaoException.class, () -> {
            usuarioService.validarDadosCadastro(nomeVazio, email, senha);
        });
    }
    
    @Test
    public void testValidarNomeMuitoCurto() {
        String nomeCurto = "Jo";
        String email = "teste@email.com";
        String senha = "senha123";
        
        ValidacaoException exception = assertThrows(ValidacaoException.class, () -> {
            usuarioService.validarDadosCadastro(nomeCurto, email, senha);
        });
        
        assertEquals("Nome deve ter no mínimo 3 caracteres.", exception.getMessage());
    }
    
    @Test
    public void testValidarEmailInvalido() {
        String nome = "João Silva";
        String emailInvalido = "emailsemarroba";
        String senha = "senha123";
        
        ValidacaoException exception = assertThrows(ValidacaoException.class, () -> {
            usuarioService.validarDadosCadastro(nome, emailInvalido, senha);
        });
        
        assertEquals("Email inválido.", exception.getMessage());
    }
    
    @Test
    public void testValidarSenhaMuitoCurta() {
        String nome = "João Silva";
        String email = "teste@email.com";
        String senhaCurta = "123";
        
        ValidacaoException exception = assertThrows(ValidacaoException.class, () -> {
            usuarioService.validarDadosCadastro(nome, email, senhaCurta);
        });
        
        assertEquals("Senha deve ter no mínimo 6 caracteres.", exception.getMessage());
    }
    
    @Test
    public void testAutenticarComSucesso() throws RegraNegocioException, AutenticacaoException {
        String nome = "Maria Santos";
        String email = "maria@teste.com";
        String senha = "senha456";
        usuarioService.cadastrarUsuario(nome, email, senha);
        
        Usuario usuarioAutenticado = usuarioService.autenticar(email, senha);
        
        assertNotNull(usuarioAutenticado);
        assertEquals(email, usuarioAutenticado.getEmail());
        assertEquals(nome, usuarioAutenticado.getNome());
    }
    
    @Test
    public void testAutenticarComSenhaIncorreta() throws RegraNegocioException {
        String email = "pedro@teste.com";
        String senha = "senha789";
        usuarioService.cadastrarUsuario("Pedro", email, senha);
        
        assertThrows(AutenticacaoException.class, () -> {
            usuarioService.autenticar(email, "senhaErrada");
        });
    }
    
    @Test
    public void testAutenticarUsuarioNaoCadastrado() {
        String emailNaoCadastrado = "naoexiste@teste.com";
        String senha = "senha123";
        
        assertThrows(AutenticacaoException.class, () -> {
            usuarioService.autenticar(emailNaoCadastrado, senha);
        });
    }
    
    @Test
    public void testCadastrarUsuarioComEmailDuplicado() throws RegraNegocioException {
        String email = "duplicado@teste.com";
        usuarioService.cadastrarUsuario("Usuário 1", email, "senha123");
        
        ValidacaoException exception = assertThrows(ValidacaoException.class, () -> {
            usuarioService.cadastrarUsuario("Usuário 2", email, "senha456");
        });
        
        assertEquals("Email já cadastrado no sistema.", exception.getMessage());
    }
    
    @Test
    public void testBuscarPorEmail() throws RegraNegocioException, UsuarioNaoEncontradoException {
        String nome = "Carlos Souza";
        String email = "carlos@teste.com";
        String senha = "senha321";
        usuarioService.cadastrarUsuario(nome, email, senha);
        
        Usuario usuarioEncontrado = usuarioService.buscarPorEmail(email);
        
        assertNotNull(usuarioEncontrado);
        assertEquals(nome, usuarioEncontrado.getNome());
        assertEquals(email, usuarioEncontrado.getEmail());
    }
    
    @Test
    public void testBuscarPorEmailNaoEncontrado() {
        String emailNaoExistente = "naoexiste@teste.com";
        
        assertThrows(UsuarioNaoEncontradoException.class, () -> {
            usuarioService.buscarPorEmail(emailNaoExistente);
        });
    }

    @Test
    public void testEmailExiste() throws RegraNegocioException {
        String email = "existe@teste.com";
        usuarioService.cadastrarUsuario("Teste", email, "senha123");
        
        assertTrue(usuarioService.emailExiste(email));
        assertFalse(usuarioService.emailExiste("naoexiste@teste.com"));
    }
}
