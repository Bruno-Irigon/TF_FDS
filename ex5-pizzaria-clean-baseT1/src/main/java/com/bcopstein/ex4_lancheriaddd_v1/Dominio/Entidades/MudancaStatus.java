package com.bcopstein.ex4_lancheriaddd_v1.Dominio.Entidades;

import java.time.LocalDateTime;

// registro de uma mudanca de status do pedido
public record MudancaStatus(Pedido.Status status, LocalDateTime dataHora) { }
