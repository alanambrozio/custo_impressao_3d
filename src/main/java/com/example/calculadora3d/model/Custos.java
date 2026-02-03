package com.example.calculadora3d.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Custos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private Double perdaMaterial; // em porcentagem
    private Double acabamentoCusto; // em porcentagem
    private Double precoKWh; // em reais por kWh
}
