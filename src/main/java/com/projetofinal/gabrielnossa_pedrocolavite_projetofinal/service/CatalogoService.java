package com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.service;

import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.exception.RegraNegocioException;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.exception.ValidacaoException;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.model.*;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.factory.SessaoUsuario;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CatalogoService {
    private static Long proximoId = 1L;

    public CatalogoService() {
    }

    public ItemCatalogo adicionarItem(ItemCatalogo item) throws RegraNegocioException {
        validarUsuarioLogado();
        validarItem(item);
        
        item.setId(proximoId++);
        
        Usuario usuarioLogado = SessaoUsuario.getInstancia().getUsuarioLogado();
        usuarioLogado.adicionarItem(item);
        
        return item;
    }

    public void removerItem(Long id) throws RegraNegocioException {
        validarUsuarioLogado();
        
        Usuario usuarioLogado = SessaoUsuario.getInstancia().getUsuarioLogado();
        ItemCatalogo item = buscarItemNoUsuario(id);
        
        if (item == null) {
            throw new ValidacaoException("Item não encontrado.");
        }
        
        usuarioLogado.removerItem(item);
    }

    public void atualizarItem(ItemCatalogo item) throws RegraNegocioException {
        validarUsuarioLogado();
        validarItem(item);
        
        Usuario usuarioLogado = SessaoUsuario.getInstancia().getUsuarioLogado();
        ItemCatalogo itemExistente = buscarItemNoUsuario(item.getId());
        
        if (itemExistente == null) {
            throw new ValidacaoException("Item não encontrado no catálogo.");
        }
        
        usuarioLogado.removerItem(itemExistente);
        usuarioLogado.adicionarItem(item);
    }
    
    private ItemCatalogo buscarItemNoUsuario(Long id) {
        Usuario usuarioLogado = SessaoUsuario.getInstancia().getUsuarioLogado();
        if (usuarioLogado == null || usuarioLogado.getCatalogo() == null) {
            return null;
        }
        
        return usuarioLogado.getCatalogo().stream()
                .filter(item -> item.getId() != null && item.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public List<ItemCatalogo> listarTodos() throws RegraNegocioException {
        validarUsuarioLogado();
        Usuario usuarioLogado = SessaoUsuario.getInstancia().getUsuarioLogado();
        return new ArrayList<>(usuarioLogado.getCatalogo());
    }

    public List<ItemCatalogo> buscarPorTitulo(String titulo) throws RegraNegocioException {
        validarUsuarioLogado();
        
        return listarTodos().stream()
                .filter(item -> item.getTitulo().toLowerCase().contains(titulo.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<ItemCatalogo> filtrarPorTipo(String tipo) throws RegraNegocioException {
        validarUsuarioLogado();
        
        return listarTodos().stream()
                .filter(item -> item.getTipoItem().equalsIgnoreCase(tipo))
                .collect(Collectors.toList());
    }

    public List<ItemCatalogo> filtrarPorStatus(String status) throws RegraNegocioException {
        validarUsuarioLogado();
        
        return listarTodos().stream()
                .filter(item -> item.getStatus().equalsIgnoreCase(status))
                .collect(Collectors.toList());
    }

    public List<ItemCatalogo> filtrarPorGenero(String genero) throws RegraNegocioException {
        validarUsuarioLogado();
        
        return listarTodos().stream()
                .filter(item -> item.getGenero().equalsIgnoreCase(genero))
                .collect(Collectors.toList());
    }

    public ItemCatalogo buscarPorId(Long id) throws ValidacaoException {
        ItemCatalogo item = buscarItemNoUsuario(id);
        if (item == null) {
            throw new ValidacaoException("Item não encontrado com ID: " + id);
        }
        return item;
    }

    public void validarUsuarioLogado() throws ValidacaoException {
        if (!SessaoUsuario.getInstancia().isUsuarioLogado()) {
            throw new ValidacaoException("Nenhum usuário está logado no sistema.");
        }
    }

    public void validarItem(ItemCatalogo item) throws ValidacaoException {
        if (item == null) {
            throw new ValidacaoException("Item não pode ser nulo.");
        }
        
        if (item.getTitulo() == null || item.getTitulo().trim().isEmpty()) {
            throw new ValidacaoException("Título é obrigatório.");
        }
        
        if (item.getGenero() == null || item.getGenero().trim().isEmpty()) {
            throw new ValidacaoException("Gênero é obrigatório.");
        }
        
        if (item.getAnoLancamento() == null || item.getAnoLancamento() < 1800 || item.getAnoLancamento() > 2100) {
            throw new ValidacaoException("Ano de lançamento inválido.");
        }
        
        if (item.getAvaliacao() != null && (item.getAvaliacao() < 0 || item.getAvaliacao() > 10)) {
            throw new ValidacaoException("Avaliação deve estar entre 0 e 10.");
        }
    }

    public Map<String, Integer> calcularEstatisticas() throws RegraNegocioException {
        validarUsuarioLogado();
        
        List<ItemCatalogo> todosItens = listarTodos();
        Map<String, Integer> stats = new HashMap<>();
        
        stats.put("total", todosItens.size());
        stats.put("filmes", (int) todosItens.stream().filter(i -> i instanceof Filme).count());
        stats.put("series", (int) todosItens.stream().filter(i -> i instanceof Serie).count());
        stats.put("livros", (int) todosItens.stream().filter(i -> i instanceof Livro).count());
        
        return stats;
    }
}
