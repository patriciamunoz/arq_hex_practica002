package com.cursospringboot.init.infrastructure.adapter.out.persistence.jdbc;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import com.cursospringboot.init.domain.model.Pedido;
import com.cursospringboot.init.domain.repository.PedidoRepository;

@Repository
public class PedidoRepositoryJdbc implements PedidoRepository {

	private final JdbcTemplate template;

	private final RowMapper<Pedido> mapper = (r, f) -> new Pedido(
			r.getInt("idPedido"),
			r.getInt("codigoProducto"),
			r.getInt("unidades"),
			r.getDouble("total"),
			r.getTimestamp("fechaPedido") != null ? r.getTimestamp("fechaPedido").toLocalDateTime() : null);

	public PedidoRepositoryJdbc(JdbcTemplate template) {
		this.template = template;
	}

	@Override
	public List<Pedido> buscarTodos() {
		return template.query("select * from pedidos", mapper);
	}

	@Override
	public Pedido guardar(Pedido pedido) {
		if (pedido.getIdPedido() != null) {
			int filas = template.update("update pedidos set codigoProducto=?, unidades=?, total=?, fechaPedido=? where idPedido=?",
					pedido.getCodigoProducto(),
					pedido.getUnidades(),
					pedido.getTotal(),
					Timestamp.valueOf(pedido.getFechaPedido()),
					pedido.getIdPedido());
			if (filas > 0) {
				return pedido;
			}
		}

		KeyHolder keyHolder = new GeneratedKeyHolder();
		template.update(con -> {
			PreparedStatement ps = con.prepareStatement(
					"insert into pedidos (codigoProducto, unidades, total, fechaPedido) values(?,?,?,?)",
					Statement.RETURN_GENERATED_KEYS);
			ps.setInt(1, pedido.getCodigoProducto());
			ps.setInt(2, pedido.getUnidades());
			ps.setDouble(3, pedido.getTotal());
			ps.setTimestamp(4, Timestamp.valueOf(pedido.getFechaPedido()));
			return ps;
		}, keyHolder);

		return new Pedido(
				keyHolder.getKey().intValue(),
				pedido.getCodigoProducto(),
				pedido.getUnidades(),
				pedido.getTotal(),
				pedido.getFechaPedido());
	}
}
