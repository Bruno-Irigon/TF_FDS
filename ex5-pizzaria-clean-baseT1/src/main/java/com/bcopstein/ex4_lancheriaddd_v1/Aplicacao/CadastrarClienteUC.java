package com.bcopstein.ex4_lancheriaddd_v1.Aplicacao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.Requests.CadastroClienteRequest;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Cliente;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.ClientesService;

@Component
public class CadastrarClienteUC {
    private ClientesService clientesService;

    @Autowired
    public CadastrarClienteUC(ClientesService clientesService){
        this.clientesService = clientesService;
    }

    public Cliente run(CadastroClienteRequest req){
        return clientesService.cadastra(req.cpf(), req.nome(), req.celular(), req.endereco(), req.email(), req.senha());
    }
}