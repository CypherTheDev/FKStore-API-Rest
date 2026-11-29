package com.fkstore.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fkstore.api.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
