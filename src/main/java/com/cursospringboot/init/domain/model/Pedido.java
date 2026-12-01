package com.cursospringboot.init.domain.model;

import java.time.LocalDateTime;

public class Pedido {
	private final Integer idPedido;
	private final int codigoProducto;
	private final int unidades;
	private final double total;
	private final LocalDateTime fechaPedido;

	public Pedido(Integer idPedido, int codigoProducto, int unidades, double total, LocalDateTime fechaPedido) {
		this.idPedido = idPedido;
		this.codigoProducto = codigoProducto;
		this.unidades = unidades;
		this.total = total;
		this.fechaPedido = fechaPedido;
	}

	public static Pedido crear(Integer idPedido, Producto producto, int unidades) {
		producto.reducirStock(unidades);
		return new Pedido(
				idPedido,
				producto.getCodigoProducto(),
				unidades,
				unidades * producto.getPrecio(),
				LocalDateTime.now());
	}

	public Integer getIdPedido() {
		return idPedido;
	}

	public int getCodigoProducto() {
		return codigoProducto;
	}

	public int getUnidades() {
		return unidades;
	}

	public double getTotal() {
		return total;
	}

	public LocalDateTime getFechaPedido() {
		return fechaPedido;
	}
}
