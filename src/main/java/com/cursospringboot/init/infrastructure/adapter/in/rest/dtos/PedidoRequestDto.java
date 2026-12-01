package com.cursospringboot.init.infrastructure.adapter.in.rest.dtos;

import java.time.LocalDateTime;

public record PedidoRequestDto(Integer idPedido, Integer codigoProducto, Integer unidades, Double total,
		LocalDateTime fechaPedido) {

}
