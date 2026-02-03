package com.example.calculadora3d.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Peca {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private Double peso; // em gramas
    private Double tempoDeImpressao; // em minutos
    private Double custoTotal;
    @ManyToOne
    private Material material;
    @ManyToOne
    private Impressora impressora;
    @ManyToOne(cascade = CascadeType.ALL)
    private Custos custos;
}
