package com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.model;

public class Livro extends ItemCatalogo {
    private String autor;
    private Integer numeroPaginas;
    private Integer paginasLidas;
    private String editora;
    private String isbn;

    public Livro() {
        super();
        this.paginasLidas = 0;
    }

    public Livro(Long id, String titulo, String genero, Integer anoLancamento, String autor, Integer numeroPaginas) {
        super(id, titulo, genero, anoLancamento);
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
        this.paginasLidas = 0;
    }

    @Override
    public String getTipoItem() {
        return "Livro";
    }

    @Override
    public String getProgresso() {
        if (numeroPaginas == null || numeroPaginas == 0) {
            return "0%";
        }
        double percentual = (paginasLidas * 100.0) / numeroPaginas;
        return String.format("%.1f%% (%d/%d págs)", percentual, paginasLidas, numeroPaginas);
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public Integer getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(Integer numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }

    public Integer getPaginasLidas() {
        return paginasLidas;
    }

    public void setPaginasLidas(Integer paginasLidas) {
        this.paginasLidas = paginasLidas;
    }

    public String getEditora() {
        return editora;
    }

    public void setEditora(String editora) {
        this.editora = editora;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    @Override
    public String toString() {
        return super.toString() + " - " + autor + " (" + getProgresso() + ")";
    }
}
