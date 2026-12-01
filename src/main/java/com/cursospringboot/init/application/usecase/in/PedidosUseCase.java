package com.cursospringboot.init.application.usecase.in;

import java.util.List;
import java.util.Optional;

import com.cursospringboot.init.domain.model.Pedido;

public interface PedidosUseCase {
	List<Pedido> pedidos();

	Optional<Pedido> altaPedido(Integer idPedido, int codigoProducto, int unidades);
}
