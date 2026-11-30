package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Cliente;

// sessoes guardadas so em memoria: reiniciou a aplicacao, todo mundo precisa entrar de novo
@Service
public class SessaoServiceMemoria implements ISessaoService {
    private Map<String, Cliente> sessoes = new ConcurrentHashMap<>();

    @Override
    public String abreSessao(Cliente cliente) {
        String token = UUID.randomUUID().toString();
        sessoes.put(token, cliente);
        return token;
    }

    @Override
    public Cliente clienteDaSessao(String token) {
        if (token == null) {
            return null;
        }
        return sessoes.get(token);
    }
}
