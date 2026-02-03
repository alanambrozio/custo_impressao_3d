package com.example.calculadora3d.repository;

import com.example.calculadora3d.model.Custos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustosRepository extends JpaRepository<Custos, Long> {
}
