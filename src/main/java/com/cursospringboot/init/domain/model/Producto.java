package com.cursospringboot.init.domain.model;

public class Producto {
	private final int codigoProducto;
	private final String nombre;
	private final double precio;
	private int stock;

	public Producto(int codigoProducto, String nombre, double precio, int stock) {
		this.codigoProducto = codigoProducto;
		this.nombre = nombre;
		this.precio = precio;
		this.stock = stock;
	}

	public void reducirStock(int unidades) {
		stock -= unidades;
	}

	public int getCodigoProducto() {
		return codigoProducto;
	}

	public String getNombre() {
		return nombre;
	}

	public double getPrecio() {
		return precio;
	}

	public int getStock() {
		return stock;
	}
}
