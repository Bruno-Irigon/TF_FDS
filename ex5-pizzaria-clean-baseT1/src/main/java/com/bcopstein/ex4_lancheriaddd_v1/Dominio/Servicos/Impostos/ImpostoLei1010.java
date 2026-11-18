package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.Impostos;

import org.springframework.stereotype.Component;

// imposto unico de 10% sobre o somatorio dos itens (regra atual da pizzaria)
@Component
public class ImpostoLei1010 implements CalculoImposto {

    @Override
    public String getLei() {
        return "Lei1010";
    }

    @Override
    public double calculaImposto(double valorItens) {
        return valorItens * 0.10;
    }
}
