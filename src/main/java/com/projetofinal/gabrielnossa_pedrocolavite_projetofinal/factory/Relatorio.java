package com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.factory;

import com.projetofinal.gabrielnossa_pedrocolavite_projetofinal.model.ItemCatalogo;
import java.util.List;

public interface Relatorio {
    String gerarRelatorio(List<ItemCatalogo> itens);
    String getTipoRelatorio();
}
