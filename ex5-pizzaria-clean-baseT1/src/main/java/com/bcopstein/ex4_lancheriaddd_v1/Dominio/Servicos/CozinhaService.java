package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos;

import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Dados.PedidosRepository;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;

@Service
public class CozinhaService implements ICozinhaService {
    private Queue<Pedido> filaEntrada;
    private Pedido emPreparacao;
    private PedidosRepository pedidosRepository;
    private IEntregaService entregaService;

    private ScheduledExecutorService scheduler;

    @Autowired
    public CozinhaService(PedidosRepository pedidosRepository, IEntregaService entregaService) {
        this.pedidosRepository = pedidosRepository;
        this.entregaService = entregaService;
        filaEntrada = new LinkedBlockingQueue<Pedido>();
        emPreparacao = null;
        scheduler = Executors.newSingleThreadScheduledExecutor();
    }

    // muda o status no objeto e grava no banco (com data/hora no historico)
    private void mudaStatus(Pedido pedido, Pedido.Status status){
        pedido.setStatus(status);
        pedidosRepository.atualizaStatus(pedido.getId(), status);
    }

    private synchronized void colocaEmPreparacao(Pedido pedido){
        mudaStatus(pedido, Pedido.Status.PREPARACAO);
        emPreparacao = pedido;
        System.out.println("Pedido em preparacao: "+pedido.getId());
        // Agenda pedidoPronto para ser chamado em 5 segundos
        scheduler.schedule(() -> pedidoPronto(), 5, TimeUnit.SECONDS);
    }

    @Override
    public synchronized void chegadaDePedido(Pedido p) {
        mudaStatus(p, Pedido.Status.AGUARDANDO);
        filaEntrada.add(p);
        System.out.println("Pedido na fila de entrada: "+p.getId());
        if (emPreparacao == null) {
            colocaEmPreparacao(filaEntrada.poll());
        }
    }

    @Override
    public synchronized void pedidoPronto() {
        mudaStatus(emPreparacao, Pedido.Status.PRONTO);
        System.out.println("Pedido pronto: "+emPreparacao.getId());
        // pedido pronto vai para o setor de entregas
        entregaService.chegadaDePedido(emPreparacao);
        emPreparacao = null;
        // Se tem pedidos na fila, programa a preparação para daqui a 1 segundo
        if (!filaEntrada.isEmpty()){
            Pedido prox = filaEntrada.poll();
            scheduler.schedule(() -> colocaEmPreparacao(prox), 1, TimeUnit.SECONDS);
        }
    }
}
