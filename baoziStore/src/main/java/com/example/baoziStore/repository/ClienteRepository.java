package com.example.baoziStore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.baoziStore.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}



