package com.login.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.login.entity.Produto;

public interface ProdutoRepository extends JpaRepository <Produto, Long> {

}
