package com.example.calculadora3d.controller;

import com.example.calculadora3d.model.Peca;
import com.example.calculadora3d.repository.PecaRepository;
import com.example.calculadora3d.service.CalculadoraService;
import com.example.calculadora3d.service.PecaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pecas")
public class PecaController {
    @Autowired
    private PecaRepository pecaRepository;

    @Autowired
    private CalculadoraService calculadoraService;

    @Autowired
    private PecaService pecaService;

    @PostMapping
    public Peca calcularCustoESalvar(@RequestBody Peca peca) {
        return pecaService.salvarECalcular(peca);
    }

    @GetMapping
    public List<Peca> listarHistorico() {
        return pecaRepository.findAll();
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        pecaRepository.deleteById(id);
    }
}
