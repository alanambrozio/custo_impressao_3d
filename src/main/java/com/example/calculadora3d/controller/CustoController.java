package com.example.calculadora3d.controller;

import com.example.calculadora3d.model.Custos;
import com.example.calculadora3d.repository.CustosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/custos")
public class CustoController {
    @Autowired
    private CustosRepository custosRepository;

    @GetMapping
    public List<Custos> listar() {
        return custosRepository.findAll();
    }

    @PostMapping
    public Custos salvar(@RequestBody Custos custos){
        return custosRepository.save(custos);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id){
        custosRepository.deleteById(id);
    }
}
