package com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.model;

import java.time.LocalDate;

public abstract class ItemCatalogo {
    private Long id;
    private String titulo;
    private String genero;
    private Integer anoLancamento;
    private Double avaliacao;
    private String status;
    private LocalDate dataAdicao;
    private String observacoes;
    private String imagemUrl;

    public ItemCatalogo() {
        this.dataAdicao = LocalDate.now();
        this.status = "Planejado";
    }

    public ItemCatalogo(Long id, String titulo, String genero, Integer anoLancamento) {
        this();
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.anoLancamento = anoLancamento;
    }

    public abstract String getTipoItem();
    
    public abstract String getProgresso();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Integer getAnoLancamento() {
        return anoLancamento;
    }

    public void setAnoLancamento(Integer anoLancamento) {
        this.anoLancamento = anoLancamento;
    }

    public Double getAvaliacao() {
        return avaliacao;
    }

    public void setAvaliacao(Double avaliacao) {
        this.avaliacao = avaliacao;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getDataAdicao() {
        return dataAdicao;
    }

    public void setDataAdicao(LocalDate dataAdicao) {
        this.dataAdicao = dataAdicao;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public String getImagemUrl() {
        return imagemUrl;
    }

    public void setImagemUrl(String imagemUrl) {
        this.imagemUrl = imagemUrl;
    }

    @Override
    public String toString() {
        return titulo + " (" + anoLancamento + ") - " + getTipoItem();
    }
}
