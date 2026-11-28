package com.bcopstein.ex4_lancheriaddd_v1.Aplicacao;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.PedidoService;

@Component
public class ListarPedidosEntreguesUC {
    private PedidoService pedidoService;

    @Autowired
    public ListarPedidosEntreguesUC(PedidoService pedidoService){
        this.pedidoService = pedidoService;
    }

    // datas inclusivas: do inicio do dia "de" ate o fim do dia "ate"
    public List<Pedido> run(LocalDate de, LocalDate ate){
        if (de == null || ate == null) {
            throw new IllegalArgumentException("Informe as duas datas");
        }
        return pedidoService.recuperaEntreguesEntre(de.atStartOfDay(), ate.atTime(23, 59, 59));
    }
}