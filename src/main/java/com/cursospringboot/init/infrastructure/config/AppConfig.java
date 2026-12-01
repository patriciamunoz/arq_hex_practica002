package com.cursospringboot.init.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.cursospringboot.init.application.service.PedidosService;
import com.cursospringboot.init.application.usecase.in.PedidosUseCase;
import com.cursospringboot.init.domain.repository.PedidoRepository;
import com.cursospringboot.init.domain.repository.ProductoRepository;

@Configuration
public class AppConfig {

	@Bean
	public PedidosUseCase pedidosService(PedidoRepository pedidoRepository,
			ProductoRepository productoRepository) {
		return new PedidosService(pedidoRepository, productoRepository);
	}
}
