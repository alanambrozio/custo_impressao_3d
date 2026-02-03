package com.example.calculadora3d.repository;

import com.example.calculadora3d.model.Impressora;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ImpressoraRepository extends JpaRepository<Impressora, Long> {
}
