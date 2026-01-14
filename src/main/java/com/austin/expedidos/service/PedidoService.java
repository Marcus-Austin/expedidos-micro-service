package com.austin.expedidos.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import com.austin.expedidos.client.ProductClient;
import com.austin.expedidos.dto.ProductResponse;
import com.austin.expedidos.model.Pedido;
import com.austin.expedidos.repository.PedidoRepository;

@Service
public class PedidoService {

private final PedidoRepository pedidoRepository;
private final ProductClient productClient;

    public PedidoService(PedidoRepository pedidoRepository, ProductClient productClient) {
        this.pedidoRepository = pedidoRepository;
        this.productClient = productClient;
    }
    
    public Pedido createPedido(Long productId, Integer quantidade){

       ProductResponse product = productClient.getProductById(productId);
       Pedido pedido = new Pedido();
        pedido.setProductId(productId);
        pedido.setQuantidade(quantidade);
         pedido.setValorTotal(product.price().multiply(BigDecimal.valueOf(quantidade)));
         return pedidoRepository.save(pedido);
    }


}
