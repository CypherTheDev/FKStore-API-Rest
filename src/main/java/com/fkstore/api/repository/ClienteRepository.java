package com.fkstore.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fkstore.api.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
