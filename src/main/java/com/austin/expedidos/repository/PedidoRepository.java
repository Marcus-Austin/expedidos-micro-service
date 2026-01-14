package com.austin.expedidos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.austin.expedidos.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

}
