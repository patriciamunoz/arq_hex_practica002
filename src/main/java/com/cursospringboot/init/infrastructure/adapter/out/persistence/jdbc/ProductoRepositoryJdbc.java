package com.cursospringboot.init.infrastructure.adapter.out.persistence.jdbc;

import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.cursospringboot.init.domain.model.Producto;
import com.cursospringboot.init.domain.repository.ProductoRepository;

@Repository
public class ProductoRepositoryJdbc implements ProductoRepository {

	private final JdbcTemplate template;

	private final RowMapper<Producto> mapper = (r, f) -> new Producto(
			r.getInt("codigoProducto"),
			r.getString("producto"),
			r.getDouble("precio"),
			r.getInt("stock"));

	public ProductoRepositoryJdbc(JdbcTemplate template) {
		this.template = template;
	}

	@Override
	public Optional<Producto> buscarPorId(int codigoProducto) {
		String sql = "select * from productos where codigoProducto=?";
		List<Producto> productos = template.query(sql, mapper, codigoProducto);
		return productos.stream().findFirst();
	}

	@Override
	public void guardar(Producto producto) {
		int filas = template.update("update productos set producto=?, precio=?, stock=? where codigoProducto=?",
				producto.getNombre(),
				producto.getPrecio(),
				producto.getStock(),
				producto.getCodigoProducto());
		if (filas == 0) {
			template.update("insert into productos (codigoProducto, producto, precio, stock) values(?,?,?,?)",
					producto.getCodigoProducto(),
					producto.getNombre(),
					producto.getPrecio(),
					producto.getStock());
		}
	}
}
