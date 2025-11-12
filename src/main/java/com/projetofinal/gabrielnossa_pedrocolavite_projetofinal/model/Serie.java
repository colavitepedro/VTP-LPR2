package com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.model;

public class Serie extends ItemCatalogo {
    private Integer numeroTemporadas;
    private Integer episodiosTotais;
    private Integer episodiosAssistidos;
    private String plataforma;

    public Serie() {
        super();
        this.episodiosAssistidos = 0;
    }

    public Serie(Long id, String titulo, String genero, Integer anoLancamento, Integer numeroTemporadas, Integer episodiosTotais) {
        super(id, titulo, genero, anoLancamento);
        this.numeroTemporadas = numeroTemporadas;
        this.episodiosTotais = episodiosTotais;
        this.episodiosAssistidos = 0;
    }

    @Override
    public String getTipoItem() {
        return "Série";
    }

    @Override
    public String getProgresso() {
        if (episodiosTotais == null || episodiosTotais == 0) {
            return "0%";
        }
        double percentual = (episodiosAssistidos * 100.0) / episodiosTotais;
        return String.format("%.1f%% (%d/%d eps)", percentual, episodiosAssistidos, episodiosTotais);
    }

    public Integer getNumeroTemporadas() {
        return numeroTemporadas;
    }

    public void setNumeroTemporadas(Integer numeroTemporadas) {
        this.numeroTemporadas = numeroTemporadas;
    }

    public Integer getEpisodiosTotais() {
        return episodiosTotais;
    }

    public void setEpisodiosTotais(Integer episodiosTotais) {
        this.episodiosTotais = episodiosTotais;
    }

    public Integer getEpisodiosAssistidos() {
        return episodiosAssistidos;
    }

    public void setEpisodiosAssistidos(Integer episodiosAssistidos) {
        this.episodiosAssistidos = episodiosAssistidos;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    @Override
    public String toString() {
        return super.toString() + " - " + numeroTemporadas + " temporadas (" + getProgresso() + ")";
    }
}
