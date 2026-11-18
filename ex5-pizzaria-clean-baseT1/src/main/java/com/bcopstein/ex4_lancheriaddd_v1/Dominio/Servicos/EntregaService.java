package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos;

import java.util.Queue;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Dados.PedidosRepository;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;

// Entrega simulada igual a cozinha: um entregador so, cada entrega leva 5 segundos
@Service
public class EntregaService implements IEntregaService {
    private Queue<Pedido> filaEntrega;
    private Pedido emTransporte;
    private PedidosRepository pedidosRepository;

    private ScheduledExecutorService scheduler;

    @Autowired
    public EntregaService(PedidosRepository pedidosRepository) {
        this.pedidosRepository = pedidosRepository;
        filaEntrega = new LinkedBlockingQueue<Pedido>();
        emTransporte = null;
        scheduler = Executors.newSingleThreadScheduledExecutor();
    }

    private synchronized void colocaEmTransporte(Pedido pedido){
        pedido.setStatus(Pedido.Status.TRANSPORTE);
        pedidosRepository.atualizaStatus(pedido.getId(), Pedido.Status.TRANSPORTE);
        emTransporte = pedido;
        System.out.println("Pedido em transporte: "+pedido.getId());
        // Agenda pedidoEntregue para ser chamado em 5 segundos
        scheduler.schedule(() -> pedidoEntregue(), 5, TimeUnit.SECONDS);
    }

    @Override
    public synchronized void chegadaDePedido(Pedido p) {
        filaEntrega.add(p);
        System.out.println("Pedido na fila de entrega: "+p.getId());
        if (emTransporte == null) {
            colocaEmTransporte(filaEntrega.poll());
        }
    }

    @Override
    public synchronized void pedidoEntregue() {
        emTransporte.setStatus(Pedido.Status.ENTREGUE);
        pedidosRepository.atualizaStatus(emTransporte.getId(), Pedido.Status.ENTREGUE);
        System.out.println("Pedido entregue: "+emTransporte.getId());
        emTransporte = null;
        // Se tem pedidos na fila, o entregador pega o proximo daqui a 1 segundo
        if (!filaEntrega.isEmpty()){
            Pedido prox = filaEntrega.poll();
            scheduler.schedule(() -> colocaEmTransporte(prox), 1, TimeUnit.SECONDS);
        }
    }
}
