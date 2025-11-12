package com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.factory;

import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.model.ItemCatalogo;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class RelatorioPorGenero implements Relatorio {
    
    @Override
    public String gerarRelatorio(List<ItemCatalogo> itens) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== RELATÓRIO POR GÊNERO ===\n\n");
        
        Map<String, List<ItemCatalogo>> itensPorGenero = itens.stream()
                .collect(Collectors.groupingBy(ItemCatalogo::getGenero));
        
        itensPorGenero.forEach((genero, lista) -> {
            sb.append("Gênero: ").append(genero).append(" (").append(lista.size()).append(" itens)\n");
            lista.forEach(item -> sb.append("  - ").append(item.getTitulo()).append("\n"));
            sb.append("\n");
        });
        
        return sb.toString();
    }
    
    @Override
    public String getTipoRelatorio() {
        return "Relatório por Gênero";
    }
}
