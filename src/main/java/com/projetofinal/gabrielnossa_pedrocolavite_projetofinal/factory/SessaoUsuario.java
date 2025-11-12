package com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.factory;

import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.model.ItemCatalogo;
import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.model.Usuario;

public class SessaoUsuario {
    private static SessaoUsuario instancia;
    private Usuario usuarioLogado;
    private ItemCatalogo itemEmEdicao;

    private SessaoUsuario() {
    }

    public static SessaoUsuario getInstancia() {
        if (instancia == null) {
            instancia = new SessaoUsuario();
        }
        return instancia;
    }

    public Usuario getUsuarioLogado() {
        return usuarioLogado;
    }

    public void setUsuarioLogado(Usuario usuarioLogado) {
        this.usuarioLogado = usuarioLogado;
    }

    public boolean isUsuarioLogado() {
        return usuarioLogado != null;
    }

    public ItemCatalogo getItemEmEdicao() {
        return itemEmEdicao;
    }

    public void setItemEmEdicao(ItemCatalogo itemEmEdicao) {
        this.itemEmEdicao = itemEmEdicao;
    }

    public void limparSessao() {
        this.usuarioLogado = null;
        this.itemEmEdicao = null;
    }

    @Override
    public String toString() {
        return "SessaoUsuario{" +
                "usuarioLogado=" + (usuarioLogado != null ? usuarioLogado.getNome() : "Nenhum") +
                '}';
    }
}
