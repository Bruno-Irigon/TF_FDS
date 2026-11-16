package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Apresentacao;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Apresentacao.Presenters.PoliticaDescontoPresenter;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.DefinePoliticaDescontoUC;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.RecuperaPoliticasDescontoUC;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.Responses.PoliticasDescontoResponse;

@RestController
@RequestMapping("/descontos")
public class DescontosController {
    private RecuperaPoliticasDescontoUC recuperaPoliticasUC;
    private DefinePoliticaDescontoUC definePoliticaUC;

    public DescontosController(RecuperaPoliticasDescontoUC recuperaPoliticasUC,
                               DefinePoliticaDescontoUC definePoliticaUC) {
        this.recuperaPoliticasUC = recuperaPoliticasUC;
        this.definePoliticaUC = definePoliticaUC;
    }

    // UC3
    @GetMapping("/politicas")
    @CrossOrigin("*")
    public List<PoliticaDescontoPresenter> listaPoliticas(){
        PoliticasDescontoResponse resp = recuperaPoliticasUC.run();
        return resp.politicas().stream()
            .map(p -> new PoliticaDescontoPresenter(p.getCodigo(), p.getDescricao(),
                                                    p.getCodigo().equals(resp.codigoCorrente())))
            .toList();
    }

    // UC4
    @PostMapping("/corrente/{codigo}")
    @CrossOrigin("*")
    public ResponseEntity<String> definePolitica(@PathVariable(value="codigo") String codigo){
        boolean ok = definePoliticaUC.run(codigo);
        if (!ok) {
            return ResponseEntity.badRequest().body("Politica de desconto " + codigo + " nao existe");
        }
        return ResponseEntity.ok("Politica de desconto corrente: " + codigo);
    }
}
