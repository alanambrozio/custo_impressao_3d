package com.example.calculadora3d.service;

import com.example.calculadora3d.model.Custos;
import com.example.calculadora3d.model.Impressora;
import com.example.calculadora3d.model.Material;
import com.example.calculadora3d.model.Peca;
import com.example.calculadora3d.repository.CustosRepository;
import com.example.calculadora3d.repository.ImpressoraRepository;
import com.example.calculadora3d.repository.MaterialRepository;
import com.example.calculadora3d.repository.PecaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PecaService {

    @Autowired
    private CalculadoraService calculadoraService;

    @Autowired
    private PecaRepository pecaRepository;

    @Autowired
    private MaterialRepository materialRepository;

    @Autowired
    private ImpressoraRepository impressoraRepository;

    @Autowired
    private CustosRepository custosRepository;


    public Peca salvarECalcular(Peca peca) {

        Custos custosReais = custosRepository.findById(peca.getCustos().getId())
                .orElseThrow(() -> new RuntimeException("Configuração de custo não encontrada!"));


        Impressora impressoraReal = impressoraRepository.findById(peca.getImpressora().getId())
                .orElseThrow(() -> new RuntimeException("Impressora não encontrada!"));

        Material materialReal = materialRepository.findById(peca.getMaterial().getId())
                .orElseThrow(() -> new RuntimeException("Material não encontrado!"));

        peca.setCustos(custosReais);
        peca.setMaterial(materialReal);
        peca.setImpressora(impressoraReal);

        // 2. Chama o cozinheiro (Service) para calcular
        double total = calculadoraService.calcularCustoImpressao(peca);
        peca.setCustoTotal(total);

        // 3. Salva na despensa (Repository) e retorna para o usuário
        return pecaRepository.save(peca);
    }
}
