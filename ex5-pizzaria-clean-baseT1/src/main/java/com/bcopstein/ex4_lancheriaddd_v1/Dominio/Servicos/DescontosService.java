package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades.Pedido;
import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.Descontos.PoliticaDesconto;

@Service
public class DescontosService {
    // o spring injeta todas as classes que implementam PoliticaDesconto
    private List<PoliticaDesconto> politicas;
    private PoliticaDesconto politicaCorrente;

    @Autowired
    public DescontosService(List<PoliticaDesconto> politicas){
        this.politicas = politicas;
        this.politicaCorrente = buscaPolitica("Fidelidade");
    }

    private PoliticaDesconto buscaPolitica(String codigo){
        for (PoliticaDesconto p : politicas) {
            if (p.getCodigo().equalsIgnoreCase(codigo)) {
                return p;
            }
        }
        return null;
    }

    public List<PoliticaDesconto> listaPoliticas(){
        return politicas;
    }

    public PoliticaDesconto getPoliticaCorrente(){
        return politicaCorrente;
    }

    public double calculaDesconto(Pedido pedido){
        return politicaCorrente.calculaDesconto(pedido);
    }

    public boolean definePoliticaCorrente(String codigo){
        PoliticaDesconto p = buscaPolitica(codigo);
        if (p == null) {
            return false;
        }
        politicaCorrente = p;
        return true;
    }
}
