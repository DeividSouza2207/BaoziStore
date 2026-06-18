package com.example.baoziStore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.baoziStore.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
