package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados.JPA.ClienteJPA_ItfRep;
import com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados.JPA.ClienteModel;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Dados.ClientesRepository;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Cliente;

@Component
public class ClientesRepositoryJPA implements ClientesRepository {
    private ClienteJPA_ItfRep clienteRep;

    @Autowired
    public ClientesRepositoryJPA(ClienteJPA_ItfRep clienteRep) {
        this.clienteRep = clienteRep;
    }

    @Override
    public Cliente recuperaPorCpf(String cpf) {
        ClienteModel cliente = clienteRep.findById(cpf).orElse(null);
        if (cliente == null) {
            return null;
        }
        return cliente.toCliente();
    }

    @Override
    public Cliente recuperaPorEmail(String email) {
        return clienteRep.findByEmail(email).map(c -> c.toCliente()).orElse(null);
    }

    @Override
    public boolean existeEmail(String email) {
        return clienteRep.existsByEmail(email);
    }

    @Override
    public void salva(Cliente c) {
        clienteRep.save(new ClienteModel(c.getCpf(), c.getNome(), c.getCelular(),
                                     c.getEndereco(), c.getEmail(), c.getSenha()));
    }
}
