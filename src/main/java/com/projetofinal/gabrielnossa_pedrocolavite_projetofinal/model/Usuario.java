package com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private Long id;
    private String nome;
    private String email;
    private String senha;
    private LocalDate dataCadastro;
    private List<ItemCatalogo> catalogo;

    public Usuario() {
        this.catalogo = new ArrayList<>();
        this.dataCadastro = LocalDate.now();
    }

    public Usuario(Long id, String nome, String email, String senha) {
        this();
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public LocalDate getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(LocalDate dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    public List<ItemCatalogo> getCatalogo() {
        return catalogo;
    }

    public void setCatalogo(List<ItemCatalogo> catalogo) {
        this.catalogo = catalogo;
    }

    public void adicionarItem(ItemCatalogo item) {
        this.catalogo.add(item);
    }

    public void removerItem(ItemCatalogo item) {
        this.catalogo.remove(item);
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", email='" + email + '\'' +
                ", totalItens=" + catalogo.size() +
                '}';
    }
}
