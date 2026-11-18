package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Servicos.Impostos;

public interface CalculoImposto {
    // numero da lei que identifica o imposto
    String getLei();
    // recebe o somatorio do custo dos itens e devolve o valor do imposto
    double calculaImposto(double valorItens);
}
