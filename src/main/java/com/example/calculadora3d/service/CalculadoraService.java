package com.example.calculadora3d.service;

import com.example.calculadora3d.model.Custos;
import com.example.calculadora3d.model.Impressora;
import com.example.calculadora3d.model.Material;
import com.example.calculadora3d.model.Peca;
import org.springframework.stereotype.Service;

@Service
public class CalculadoraService {
    public double calcularCustoImpressao(Peca peca) {
      Double custoMaterial = (peca.getPeso() / 1000) * (peca.getMaterial().getPrecoPorKg()); // Convertendo gramas para kg
        Double custoEnergia = (peca.getImpressora().getPotencia() / 1000) * (peca.getTempoDeImpressao() / 60) * peca.getCustos().getPrecoKWh();
        Double custoVariaveis = (peca.getCustos().getAcabamentoCusto()*custoMaterial) + (peca.getCustos().getPerdaMaterial()*custoMaterial);
        return custoMaterial + custoEnergia + custoVariaveis;

    }
}
