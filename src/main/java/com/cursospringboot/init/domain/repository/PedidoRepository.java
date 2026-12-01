package com.cursospringboot.init.domain.repository;

import java.util.List;

import com.cursospringboot.init.domain.model.Pedido;

public interface PedidoRepository {
	List<Pedido> buscarTodos();

	Pedido guardar(Pedido pedido);
}
