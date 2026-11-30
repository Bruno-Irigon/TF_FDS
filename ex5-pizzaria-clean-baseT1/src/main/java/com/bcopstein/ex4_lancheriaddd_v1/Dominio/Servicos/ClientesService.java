package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Dados.ClientesRepository;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Cliente;

@Service
public class ClientesService {
    private ClientesRepository clientesRepository;

    @Autowired
    public ClientesService(ClientesRepository clientesRepository){
        this.clientesRepository = clientesRepository;
    }

    public Cliente cadastra(String cpf, String nome, String celular, String endereco,
                            String email, String senha){
        if (vazio(cpf) || vazio(nome) || vazio(celular) || vazio(endereco) || vazio(email) || vazio(senha)) {
            throw new IllegalArgumentException("Todos os campos sao obrigatorios");
        }
        if (!email.contains("@")) {
            throw new IllegalArgumentException("Email invalido");
        }
        if (senha.length() < 4) {
            throw new IllegalArgumentException("Senha deve ter pelo menos 4 caracteres");
        }
        if (clientesRepository.recuperaPorCpf(cpf) != null) {
            throw new IllegalArgumentException("Ja existe cliente com o cpf " + cpf);
        }
        if (clientesRepository.existeEmail(email)) {
            throw new IllegalArgumentException("Ja existe cliente com o email " + email);
        }
        Cliente cliente = new Cliente(cpf, nome, celular, endereco, email, hashSenha(senha));
        clientesRepository.salva(cliente);
        return cliente;
    }

    // UC12: devolve o cliente se email e senha baterem, senao null
    public Cliente autentica(String email, String senha){
        if (vazio(email) || vazio(senha)) {
            return null;
        }
        Cliente cliente = clientesRepository.recuperaPorEmail(email);
        if (cliente == null || !cliente.getSenha().equals(hashSenha(senha))) {
            return null;
        }
        return cliente;
    }

    // tambem sera usado no login (UC12) para comparar a senha digitada
    public String hashSenha(String senha){
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(senha.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    private boolean vazio(String s){
        return s == null || s.isBlank();
    }
}