package com.example.calculadora3d.controller;

import com.example.calculadora3d.model.Material;
import com.example.calculadora3d.repository.MaterialRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/materiais")
public class MaterialController {
    @Autowired
    private MaterialRepository materialRepository;

    @GetMapping
    public List<Material> listar() {
        return materialRepository.findAll();
    }

    @PostMapping
    public Material salvar(@RequestBody Material material){
        return materialRepository.save(material);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id){
        materialRepository.deleteById(id);
    }

}
