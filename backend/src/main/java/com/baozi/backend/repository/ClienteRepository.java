package com.baozi.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.baozi.backend.model.Cliente;

@Repository
public interface ClienteRepository  extends JpaRepository <Cliente, Long>{



}
