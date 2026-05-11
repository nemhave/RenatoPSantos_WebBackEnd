package com.baozi.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.baozi.backend.model.Produto;

@Repository
public interface ProdutoRepository  extends JpaRepository <Produto, Long>{

}
