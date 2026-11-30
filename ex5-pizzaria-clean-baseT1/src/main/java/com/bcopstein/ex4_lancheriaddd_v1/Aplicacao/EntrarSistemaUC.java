package com.bcopstein.ex4_lancheriaddd_v1.Aplicacao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.Requests.LoginRequest;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Cliente;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.ClientesService;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.ISessaoService;

@Component
public class EntrarSistemaUC {
    private ClientesService clientesService;
    private ISessaoService sessaoService;

    @Autowired
    public EntrarSistemaUC(ClientesService clientesService, ISessaoService sessaoService){
        this.clientesService = clientesService;
        this.sessaoService = sessaoService;
    }

    // devolve o token da sessao
    public String run(LoginRequest req){
        Cliente cliente = clientesService.autentica(req.email(), req.senha());
        if (cliente == null) {
            throw new IllegalArgumentException("Email ou senha invalidos");
        }
        return sessaoService.abreSessao(cliente);
    }
}
