package com.austin.expedidos.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.austin.expedidos.model.Pedido;
import com.austin.expedidos.service.PedidoService;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService service;

    public PedidoController(PedidoService service) {
        this.service = service;
    }

    @PostMapping
    public Pedido createPedido(@RequestParam Long productId, @RequestParam Integer quantidade) {
        return service.createPedido(productId, quantidade);
    }
    
}
