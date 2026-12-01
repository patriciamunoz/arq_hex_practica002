package com.cursospringboot.init.domain.repository;

import java.util.Optional;

import com.cursospringboot.init.domain.model.Producto;

public interface ProductoRepository {
	Optional<Producto> buscarPorId(int codigoProducto);

	void guardar(Producto producto);
}
