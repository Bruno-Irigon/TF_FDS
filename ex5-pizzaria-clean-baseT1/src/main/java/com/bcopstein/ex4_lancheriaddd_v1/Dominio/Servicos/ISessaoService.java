package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Cliente;

public interface ISessaoService {
    // cria uma sessao para o cliente e devolve o token
    String abreSessao(Cliente cliente);
    // devolve o cliente dono do token (null se o token nao existir)
    Cliente clienteDaSessao(String token);
}
