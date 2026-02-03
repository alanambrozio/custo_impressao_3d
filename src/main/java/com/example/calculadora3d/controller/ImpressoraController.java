package com.example.calculadora3d.controller;

import com.example.calculadora3d.model.Impressora;
import com.example.calculadora3d.repository.ImpressoraRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/impressoras")
public class ImpressoraController {
    @Autowired
    private ImpressoraRepository impressoraRepository;

    @GetMapping
    public List<Impressora> listar() {
        return impressoraRepository.findAll();
    }

    @PostMapping
    public Impressora salvar(@RequestBody Impressora impressora) {
        return impressoraRepository.save(impressora);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        impressoraRepository.deleteById(id);
    }
}
