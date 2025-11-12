package com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.service;

import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.exception.RegraNegocioException;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.exception.ValidacaoException;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.factory.SessaoUsuario;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class CatalogoServiceTest {
    
    private CatalogoService catalogoService;
    private Usuario usuarioTeste;
    
    @BeforeEach
    public void setUp() {
        catalogoService = new CatalogoService();
        
        usuarioTeste = new Usuario(1L, "Teste", "teste@teste.com", "senha123");
        SessaoUsuario.getInstancia().setUsuarioLogado(usuarioTeste);
    }
    
    @Test
    public void testAdicionarFilmeComSucesso() throws RegraNegocioException {
        Filme filme = new Filme();
        filme.setTitulo("Matrix");
        filme.setGenero("Ficção Científica");
        filme.setAnoLancamento(1999);
        filme.setDuracaoMinutos(136);
        filme.setDiretor("Wachowski");
        
        ItemCatalogo itemAdicionado = catalogoService.adicionarItem(filme);
        
        assertNotNull(itemAdicionado);
        assertNotNull(itemAdicionado.getId());
        assertEquals("Matrix", itemAdicionado.getTitulo());
        assertEquals("Filme", itemAdicionado.getTipoItem());
    }
    
    @Test
    public void testAdicionarSerieComSucesso() throws RegraNegocioException {
        Serie serie = new Serie();
        serie.setTitulo("Breaking Bad");
        serie.setGenero("Drama");
        serie.setAnoLancamento(2008);
        serie.setNumeroTemporadas(5);
        serie.setEpisodiosTotais(62);
        
        ItemCatalogo itemAdicionado = catalogoService.adicionarItem(serie);
        
        assertNotNull(itemAdicionado);
        assertEquals("Breaking Bad", itemAdicionado.getTitulo());
        assertEquals("Série", itemAdicionado.getTipoItem());
    }
    
    @Test
    public void testAdicionarLivroComSucesso() throws RegraNegocioException {
        Livro livro = new Livro();
        livro.setTitulo("1984");
        livro.setGenero("Distopia");
        livro.setAnoLancamento(1949);
        livro.setAutor("George Orwell");
        livro.setNumeroPaginas(328);
        
        ItemCatalogo itemAdicionado = catalogoService.adicionarItem(livro);
        
        assertNotNull(itemAdicionado);
        assertEquals("1984", itemAdicionado.getTitulo());
        assertEquals("Livro", itemAdicionado.getTipoItem());
    }
    
    @Test
    public void testValidarItemNulo() {
        ValidacaoException exception = assertThrows(ValidacaoException.class, () -> {
            catalogoService.validarItem(null);
        });
        
        assertEquals("Item não pode ser nulo.", exception.getMessage());
    }
    
    @Test
    public void testValidarTituloVazio() {
        Filme filme = new Filme();
        filme.setTitulo("");
        filme.setGenero("Ação");
        filme.setAnoLancamento(2020);
        
        ValidacaoException exception = assertThrows(ValidacaoException.class, () -> {
            catalogoService.validarItem(filme);
        });
        
        assertEquals("Título é obrigatório.", exception.getMessage());
    }
    
    @Test
    public void testValidarGeneroVazio() {
        Filme filme = new Filme();
        filme.setTitulo("Filme Teste");
        filme.setGenero("");
        filme.setAnoLancamento(2020);
        
        ValidacaoException exception = assertThrows(ValidacaoException.class, () -> {
            catalogoService.validarItem(filme);
        });
        
        assertEquals("Gênero é obrigatório.", exception.getMessage());
    }
    
    @Test
    public void testValidarAnoInvalido() {
        Filme filme = new Filme();
        filme.setTitulo("Filme Teste");
        filme.setGenero("Ação");
        filme.setAnoLancamento(1500);
        
        ValidacaoException exception = assertThrows(ValidacaoException.class, () -> {
            catalogoService.validarItem(filme);
        });
        
        assertEquals("Ano de lançamento inválido.", exception.getMessage());
    }
    
    @Test
    public void testValidarAvaliacaoInvalida() {
        Filme filme = new Filme();
        filme.setTitulo("Filme Teste");
        filme.setGenero("Ação");
        filme.setAnoLancamento(2020);
        filme.setAvaliacao(15.0);
        
        ValidacaoException exception = assertThrows(ValidacaoException.class, () -> {
            catalogoService.validarItem(filme);
        });
        
        assertEquals("Avaliação deve estar entre 0 e 10.", exception.getMessage());
    }
    
    @Test
    public void testListarTodos() throws RegraNegocioException {
        Filme filme = new Filme();
        filme.setTitulo("Inception");
        filme.setGenero("Ficção");
        filme.setAnoLancamento(2010);
        catalogoService.adicionarItem(filme);
        
        Livro livro = new Livro();
        livro.setTitulo("O Hobbit");
        livro.setGenero("Fantasia");
        livro.setAnoLancamento(1937);
        livro.setAutor("J.R.R. Tolkien");
        livro.setNumeroPaginas(310);
        catalogoService.adicionarItem(livro);
        
        List<ItemCatalogo> itens = catalogoService.listarTodos();
        
        assertNotNull(itens);
        assertEquals(2, itens.size());
    }
    
    @Test
    public void testBuscarPorTitulo() throws RegraNegocioException {
        Filme filme = new Filme();
        filme.setTitulo("Interestelar");
        filme.setGenero("Ficção");
        filme.setAnoLancamento(2014);
        catalogoService.adicionarItem(filme);
        
        List<ItemCatalogo> resultados = catalogoService.buscarPorTitulo("Inter");
        
        assertNotNull(resultados);
        assertEquals(1, resultados.size());
        assertEquals("Interestelar", resultados.get(0).getTitulo());
    }
    
    @Test
    public void testFiltrarPorTipo() throws RegraNegocioException {
        Filme filme = new Filme();
        filme.setTitulo("Filme 1");
        filme.setGenero("Ação");
        filme.setAnoLancamento(2020);
        catalogoService.adicionarItem(filme);
        
        Livro livro = new Livro();
        livro.setTitulo("Livro 1");
        livro.setGenero("Romance");
        livro.setAnoLancamento(2021);
        livro.setAutor("Autor");
        livro.setNumeroPaginas(200);
        catalogoService.adicionarItem(livro);
        
        List<ItemCatalogo> filmes = catalogoService.filtrarPorTipo("Filme");
        List<ItemCatalogo> livros = catalogoService.filtrarPorTipo("Livro");
        
        assertEquals(1, filmes.size());
        assertEquals(1, livros.size());
        assertEquals("Filme", filmes.get(0).getTipoItem());
        assertEquals("Livro", livros.get(0).getTipoItem());
    }
    
    @Test
    public void testValidarUsuarioNaoLogado() {
        SessaoUsuario.getInstancia().limparSessao();
        
        ValidacaoException exception = assertThrows(ValidacaoException.class, () -> {
            catalogoService.validarUsuarioLogado();
        });
        
        assertEquals("Nenhum usuário está logado no sistema.", exception.getMessage());
        
        SessaoUsuario.getInstancia().setUsuarioLogado(usuarioTeste);
    }
    
    @Test
    public void testCalcularEstatisticas() throws RegraNegocioException {
        Filme filme = new Filme();
        filme.setTitulo("Filme");
        filme.setGenero("Ação");
        filme.setAnoLancamento(2020);
        catalogoService.adicionarItem(filme);
        
        Serie serie = new Serie();
        serie.setTitulo("Série");
        serie.setGenero("Drama");
        serie.setAnoLancamento(2021);
        serie.setNumeroTemporadas(1);
        serie.setEpisodiosTotais(10);
        catalogoService.adicionarItem(serie);
        
        Livro livro = new Livro();
        livro.setTitulo("Livro");
        livro.setGenero("Ficção");
        livro.setAnoLancamento(2022);
        livro.setAutor("Autor");
        livro.setNumeroPaginas(300);
        catalogoService.adicionarItem(livro);
        
        Map<String, Integer> stats = catalogoService.calcularEstatisticas();
        
        assertNotNull(stats);
        assertEquals(3, stats.get("total"));
        assertEquals(1, stats.get("filmes"));
        assertEquals(1, stats.get("series"));
        assertEquals(1, stats.get("livros"));
    }
    
    @Test
    public void testRemoverItem() throws RegraNegocioException {
        Filme filme = new Filme();
        filme.setTitulo("Filme para Remover");
        filme.setGenero("Ação");
        filme.setAnoLancamento(2020);
        ItemCatalogo itemAdicionado = catalogoService.adicionarItem(filme);
        
        catalogoService.removerItem(itemAdicionado.getId());
        List<ItemCatalogo> itens = catalogoService.listarTodos();
        
        assertEquals(0, itens.size());
    }
}
