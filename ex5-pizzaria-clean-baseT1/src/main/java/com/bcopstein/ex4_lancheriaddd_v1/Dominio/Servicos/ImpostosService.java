package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.Impostos.CalculoImposto;

@Service
public class ImpostosService {
    private CalculoImposto impostoCorrente;

    // o imposto usado vem da variavel de ambiente IMPOSTO_LEI (se nao tiver usa a Lei1010)
    @Autowired
    public ImpostosService(List<CalculoImposto> impostos, @Value("${IMPOSTO_LEI:Lei1010}") String lei){
        for (CalculoImposto imp : impostos) {
            if (imp.getLei().equalsIgnoreCase(lei)) {
                impostoCorrente = imp;
            }
        }
        if (impostoCorrente == null) {
            System.out.println("Imposto " + lei + " nao existe, usando o primeiro da lista");
            impostoCorrente = impostos.get(0);
        }
    }

    public String getLeiCorrente(){
        return impostoCorrente.getLei();
    }

    public double calculaImposto(double valorItens){
        return impostoCorrente.calculaImposto(valorItens);
    }
}
