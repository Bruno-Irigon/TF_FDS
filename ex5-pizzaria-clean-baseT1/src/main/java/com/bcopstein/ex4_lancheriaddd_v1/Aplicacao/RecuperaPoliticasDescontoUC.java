package com.bcopstein.ex4_lancheriaddd_v1.Aplicacao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.Responses.PoliticasDescontoResponse;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.DescontosService;

@Component
public class RecuperaPoliticasDescontoUC {
    private DescontosService descontosService;

    @Autowired
    public RecuperaPoliticasDescontoUC(DescontosService descontosService){
        this.descontosService = descontosService;
    }

    public PoliticasDescontoResponse run(){
        return new PoliticasDescontoResponse(descontosService.listaPoliticas(),
                                             descontosService.getPoliticaCorrente().getCodigo());
    }
}
