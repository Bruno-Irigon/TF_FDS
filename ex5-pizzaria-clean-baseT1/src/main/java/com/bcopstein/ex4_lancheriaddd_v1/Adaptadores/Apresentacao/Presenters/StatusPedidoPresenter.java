package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Apresentacao.Presenters;

import java.util.List;

public record StatusPedidoPresenter(long id, String status, List<MudancaStatusPresenter> historico) {}
