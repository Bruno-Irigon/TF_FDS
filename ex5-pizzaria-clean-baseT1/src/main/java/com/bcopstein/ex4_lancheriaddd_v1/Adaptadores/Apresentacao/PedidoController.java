package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Apresentacao;

import java.util.List;
import java.time.LocalDate;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Apresentacao.Presenters.ItemPedidoPresenter;
import com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Apresentacao.Presenters.MudancaStatusPresenter;
import com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Apresentacao.Presenters.PedidoPresenter;
import com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Apresentacao.Presenters.StatusPedidoPresenter;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.CancelarPedidoUC;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.PagarPedidoUC;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.StatusPedidoUC;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.SubmeterPedidoUC;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.Requests.PedidoRequest;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.Responses.StatusPedidoResponse;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.Responses.SubmeterPedidoResponse;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.ItemPedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.ListarPedidosEntreguesUC;

@RestController
@RequestMapping("/pedido")
public class PedidoController {
    private SubmeterPedidoUC submeterPedidoUC;
    private StatusPedidoUC statusPedidoUC;
    private CancelarPedidoUC cancelarPedidoUC;
    private PagarPedidoUC pagarPedidoUC;
    private ListarPedidosEntreguesUC listarEntreguesUC;

    public PedidoController(SubmeterPedidoUC submeterPedidoUC, StatusPedidoUC statusPedidoUC,
                            CancelarPedidoUC cancelarPedidoUC, PagarPedidoUC pagarPedidoUC, 
                            ListarPedidosEntreguesUC listarEntreguesUC) {
        this.submeterPedidoUC = submeterPedidoUC;
        this.statusPedidoUC = statusPedidoUC;
        this.cancelarPedidoUC = cancelarPedidoUC;
        this.pagarPedidoUC = pagarPedidoUC;
        this.listarEntreguesUC = listarEntreguesUC;
    }

    // UC6
    @PostMapping("")
    @CrossOrigin("*")
    public ResponseEntity<?> submetePedido(@RequestBody PedidoRequest request){
        try {
            SubmeterPedidoResponse resp = submeterPedidoUC.run(request);
            List<String> naoAtendidos = resp.itensNaoAtendidos().stream()
                .map(item -> item.getItem().getDescricao())
                .toList();
            return ResponseEntity.ok(montaPresenter(resp.pedido(), naoAtendidos));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // UC7
    @GetMapping("/{id}/status")
    @CrossOrigin("*")
    public ResponseEntity<?> statusPedido(@PathVariable(value="id") long id){
        try {
            StatusPedidoResponse resp = statusPedidoUC.run(id);
            List<MudancaStatusPresenter> historico = resp.historico().stream()
                .map(m -> new MudancaStatusPresenter(m.status().toString(), m.dataHora().toString()))
                .toList();
            return ResponseEntity.ok(new StatusPedidoPresenter(resp.pedido().getId(),
                                     resp.pedido().getStatus().toString(), historico));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // UC8
    @PostMapping("/{id}/cancelar")
    @CrossOrigin("*")
    public ResponseEntity<?> cancelaPedido(@PathVariable(value="id") long id){
        try {
            Pedido pedido = cancelarPedidoUC.run(id);
            return ResponseEntity.ok(montaPresenter(pedido, List.of()));
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // UC9
    @PostMapping("/{id}/pagar")
    @CrossOrigin("*")
    public ResponseEntity<?> pagaPedido(@PathVariable(value="id") long id){
        try {
            Pedido pedido = pagarPedidoUC.run(id);
            return ResponseEntity.ok("Pedido " + pedido.getId() + " pago e encaminhado para a cozinha");
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    private PedidoPresenter montaPresenter(Pedido pedido, List<String> naoAtendidos){
        List<ItemPedidoPresenter> itens = pedido.getItens().stream()
            .map(item -> new ItemPedidoPresenter(item.getItem().getId(), item.getItem().getDescricao(),
                                                 item.getQuantidade(), item.getItem().getPreco()))
            .toList();
        return new PedidoPresenter(pedido.getId(), pedido.getStatus().toString(), pedido.getCliente().getNome(),
                                   itens, pedido.getValor(), pedido.getDesconto(), pedido.getImpostos(),
                                   pedido.getValorCobrado(), naoAtendidos);
    }

    // UC10
    @GetMapping("/entregues")
    @CrossOrigin("*")
    public ResponseEntity<?> listaEntregues(
            @RequestParam("inicio") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam("fim")    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fim){
        try {
            List<PedidoPresenter> lista = listarEntreguesUC.run(inicio, fim).stream()
                .map(p -> montaPresenter(p, List.of()))
                .toList();
            return ResponseEntity.ok(lista);
        } catch (IllegalArgumentException e) {
        return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
