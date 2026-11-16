package com.bcopstein.ex4_lancheriaddd_v1.Aplicacao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.DescontosService;

@Component
public class DefinePoliticaDescontoUC {
    private DescontosService descontosService;

    @Autowired
    public DefinePoliticaDescontoUC(DescontosService descontosService){
        this.descontosService = descontosService;
    }

    public boolean run(String codigo){
        return descontosService.definePoliticaCorrente(codigo);
    }
}
