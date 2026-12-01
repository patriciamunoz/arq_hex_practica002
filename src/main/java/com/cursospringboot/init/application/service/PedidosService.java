package com.cursospringboot.init.application.service;

import java.util.List;
import java.util.Optional;

import com.cursospringboot.init.application.usecase.in.PedidosUseCase;
import com.cursospringboot.init.domain.model.Pedido;
import com.cursospringboot.init.domain.model.Producto;
import com.cursospringboot.init.domain.repository.PedidoRepository;
import com.cursospringboot.init.domain.repository.ProductoRepository;

public class PedidosService implements PedidosUseCase {

	private final PedidoRepository pedidoRepository;
	private final ProductoRepository productoRepository;

	public PedidosService(PedidoRepository pedidoRepository, ProductoRepository productoRepository) {
		this.pedidoRepository = pedidoRepository;
		this.productoRepository = productoRepository;
	}

	@Override
	public List<Pedido> pedidos() {
		return pedidoRepository.buscarTodos();
	}

	@Override
	public Optional<Pedido> altaPedido(Integer idPedido, int codigoProducto, int unidades) {

		Optional<Producto> producto = productoRepository.buscarPorId(codigoProducto);
		if (producto.isEmpty()) {
			return Optional.empty();
		}

		Pedido pedido = Pedido.crear(idPedido, producto.get(), unidades);

		Pedido guardado = pedidoRepository.guardar(pedido);
		productoRepository.guardar(producto.get());
		return Optional.of(guardado);
	}
}
