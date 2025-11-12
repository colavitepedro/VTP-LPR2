package com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.factory;

import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.model.ItemCatalogo;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class RelatorioPorTipo implements Relatorio {
    
    @Override
    public String gerarRelatorio(List<ItemCatalogo> itens) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== RELATÓRIO POR TIPO ===\n\n");
        
        Map<String, List<ItemCatalogo>> itensPorTipo = itens.stream()
                .collect(Collectors.groupingBy(ItemCatalogo::getTipoItem));
        
        itensPorTipo.forEach((tipo, lista) -> {
            sb.append("Tipo: ").append(tipo).append(" (").append(lista.size()).append(" itens)\n");
            lista.forEach(item -> sb.append("  - ").append(item.getTitulo()).append(" (").append(item.getAnoLancamento()).append(")\n"));
            sb.append("\n");
        });
        
        return sb.toString();
    }
    
    @Override
    public String getTipoRelatorio() {
        return "Relatório por Tipo";
    }
}
