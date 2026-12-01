package com.cursospringboot.init.infrastructure.adapter.in.rest.dtos;

import java.time.LocalDateTime;

import com.cursospringboot.init.domain.model.Pedido;

public record PedidoResponseDto(Integer idPedido, int codigoProducto, int unidades, double total,
		LocalDateTime fechaPedido) {

	public static PedidoResponseDto from(Pedido pedido) {
		return new PedidoResponseDto(
				pedido.getIdPedido(),
				pedido.getCodigoProducto(),
				pedido.getUnidades(),
				pedido.getTotal(),
				pedido.getFechaPedido());
	}
}
