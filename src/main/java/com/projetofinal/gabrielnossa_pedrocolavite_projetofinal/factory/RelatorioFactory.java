package com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.factory;

public class RelatorioFactory {
    
    public enum TipoRelatorio {
        POR_GENERO,
        POR_STATUS,
        POR_TIPO
    }
    
    public static Relatorio criarRelatorio(TipoRelatorio tipo) {
        switch (tipo) {
            case POR_GENERO:
                return new RelatorioPorGenero();
            case POR_STATUS:
                return new RelatorioPorStatus();
            case POR_TIPO:
                return new RelatorioPorTipo();
            default:
                throw new IllegalArgumentException("Tipo de relatório inválido: " + tipo);
        }
    }
    
    public static Relatorio criarRelatorio(String tipoString) {
        try {
            TipoRelatorio tipo = TipoRelatorio.valueOf(tipoString.toUpperCase());
            return criarRelatorio(tipo);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Tipo de relatório inválido: " + tipoString);
        }
    }
}
