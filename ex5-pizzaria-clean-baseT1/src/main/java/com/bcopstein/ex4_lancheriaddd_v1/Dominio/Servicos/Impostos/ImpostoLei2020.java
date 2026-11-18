package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.Impostos;

import org.springframework.stereotype.Component;

// segunda forma de calculo: 8% sobre os itens + taxa fixa de R$ 1,00 (valores em centavos)
@Component
public class ImpostoLei2020 implements CalculoImposto {

    @Override
    public String getLei() {
        return "Lei2020";
    }

    @Override
    public double calculaImposto(double valorItens) {
        return valorItens * 0.08 + 100;
    }
}
