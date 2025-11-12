package com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.factory;

import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.model.ItemCatalogo;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class RelatorioPorStatus implements Relatorio {
    
    @Override
    public String gerarRelatorio(List<ItemCatalogo> itens) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== RELATÓRIO POR STATUS ===\n\n");
        
        Map<String, List<ItemCatalogo>> itensPorStatus = itens.stream()
                .collect(Collectors.groupingBy(ItemCatalogo::getStatus));
        
        itensPorStatus.forEach((status, lista) -> {
            sb.append("Status: ").append(status).append(" (").append(lista.size()).append(" itens)\n");
            lista.forEach(item -> sb.append("  - ").append(item.getTitulo()).append(" - ").append(item.getTipoItem()).append("\n"));
            sb.append("\n");
        });
        
        return sb.toString();
    }
    
    @Override
    public String getTipoRelatorio() {
        return "Relatório por Status";
    }
}
