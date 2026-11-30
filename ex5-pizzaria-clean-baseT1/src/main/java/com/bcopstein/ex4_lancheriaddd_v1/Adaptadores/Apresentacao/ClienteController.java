package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Apresentacao;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Apresentacao.Presenters.ClientePresenter;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.CadastrarClienteUC;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.EntrarSistemaUC;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.Requests.LoginRequest;
import com.bcopstein.ex4_lancheriaddd_v1.Aplicacao.Requests.CadastroClienteRequest;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Cliente;

@RestController
@RequestMapping("/clientes")
public class ClienteController {
    private CadastrarClienteUC cadastrarClienteUC;
    private EntrarSistemaUC entrarSistemaUC;

    public ClienteController(CadastrarClienteUC cadastrarClienteUC, EntrarSistemaUC entrarSistemaUC) {
        this.cadastrarClienteUC = cadastrarClienteUC;
        this.entrarSistemaUC = entrarSistemaUC;
    }

    // UC11
    @PostMapping("")
    @CrossOrigin("*")
    public ResponseEntity<?> cadastra(@RequestBody CadastroClienteRequest request){
        try {
            Cliente c = cadastrarClienteUC.run(request);
            return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ClientePresenter(c.getCpf(), c.getNome(), c.getCelular(),
                                           c.getEndereco(), c.getEmail()));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // UC12
    @PostMapping("/login")
    @CrossOrigin("*")
    public ResponseEntity<?> entra(@RequestBody LoginRequest request){
        try {
            String token = entrarSistemaUC.run(request);
            return ResponseEntity.ok(Map.of("token", token));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }
    }
}
