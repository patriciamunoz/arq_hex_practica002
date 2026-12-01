package com.cursospringboot.init.infrastructure.adapter.in.rest.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cursospringboot.init.application.usecase.in.PedidosUseCase;
import com.cursospringboot.init.infrastructure.adapter.in.rest.dtos.PedidoRequestDto;
import com.cursospringboot.init.infrastructure.adapter.in.rest.dtos.PedidoResponseDto;

@RestController
@RequestMapping("pedidos")
public class PedidosController {
    private final PedidosUseCase pedidosUseCase;

    public PedidosController(PedidosUseCase pedidosUseCase) {
        this.pedidosUseCase = pedidosUseCase;
    }

    @GetMapping
    public ResponseEntity<List<PedidoResponseDto>> pedidos() {
        return ResponseEntity.ok(pedidosUseCase.pedidos().stream()
                .map(PedidoResponseDto::from)
                .toList());
    }

    @PostMapping
    public ResponseEntity<Void> altaPedido(@RequestBody PedidoRequestDto pedido) {
        try {
            if (pedidosUseCase.altaPedido(pedido.idPedido(), pedido.codigoProducto(), pedido.unidades())
                    .isPresent()) {
                return ResponseEntity.ok().build();
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return new ResponseEntity<>(HttpStatus.CONFLICT);
    }
}
