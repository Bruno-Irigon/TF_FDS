package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Dados;

import java.time.LocalDateTime;
import java.util.List;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.MudancaStatus;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;

public interface PedidosRepository {
    // grava um pedido novo e devolve ele com o id gerado
    Pedido salva(Pedido pedido);
    Pedido recuperaPorId(long id);
    // troca o status do pedido e registra a mudanca (status + data/hora) no historico
    void atualizaStatus(long idPedido, Pedido.Status status);
    void registraPagamento(long idPedido, LocalDateTime dataHora);
    List<MudancaStatus> recuperaHistorico(long idPedido);
    // quantidade de pedidos pagos pelo cliente a partir da data informada
    long quantidadePedidosPagos(String cpfCliente, LocalDateTime desde);

    // pedidos que passaram para ENTREGUE entre as duas datas
    List<Pedido> recuperaEntreguesEntre(LocalDateTime inicio, LocalDateTime fim);
}
