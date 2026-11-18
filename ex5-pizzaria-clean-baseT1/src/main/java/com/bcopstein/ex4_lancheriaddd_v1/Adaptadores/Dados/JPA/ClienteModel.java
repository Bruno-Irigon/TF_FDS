package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Dados.JPA;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Cliente;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "clientes")
public class ClienteModel {
    @Id
    private String cpf;
    private String nome;
    private String celular;
    private String endereco;
    private String email;

    protected ClienteModel() {}

    public String getCpf() { return cpf; }
    public String getNome() { return nome; }

    public Cliente toCliente() {
        return new Cliente(cpf, nome, celular, endereco, email);
    }
}
