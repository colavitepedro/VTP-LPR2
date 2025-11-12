package com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.model;

public class Filme extends ItemCatalogo {
    private Integer duracaoMinutos;
    private String diretor;
    private Boolean assistido;

    public Filme() {
        super();
        this.assistido = false;
    }

    public Filme(Long id, String titulo, String genero, Integer anoLancamento, Integer duracaoMinutos, String diretor) {
        super(id, titulo, genero, anoLancamento);
        this.duracaoMinutos = duracaoMinutos;
        this.diretor = diretor;
        this.assistido = false;
    }

    @Override
    public String getTipoItem() {
        return "Filme";
    }

    @Override
    public String getProgresso() {
        return assistido ? "Assistido" : "Não assistido";
    }

    public Integer getDuracaoMinutos() {
        return duracaoMinutos;
    }

    public void setDuracaoMinutos(Integer duracaoMinutos) {
        this.duracaoMinutos = duracaoMinutos;
    }

    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }

    public Boolean getAssistido() {
        return assistido;
    }

    public void setAssistido(Boolean assistido) {
        this.assistido = assistido;
    }

    @Override
    public String toString() {
        return super.toString() + " - Dir: " + diretor + " (" + duracaoMinutos + " min)";
    }
}
