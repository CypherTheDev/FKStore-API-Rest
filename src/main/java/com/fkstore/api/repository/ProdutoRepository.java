package com.fkstore.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fkstore.api.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
