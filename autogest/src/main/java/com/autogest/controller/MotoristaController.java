package com.autogest.controller;

import com.autogest.model.Motorista;
import com.autogest.service.MotoristaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/motoristas")
public class MotoristaController {

    @Autowired
    private MotoristaService motoristaService;

    @PostMapping
    public Motorista salvar(@RequestBody Motorista m) {
        return motoristaService.salvar(m);
    }

    @GetMapping
    public List<Motorista> listar() {
        return motoristaService.listar();
    }

    @GetMapping("/{id}")
    public Motorista buscar(@PathVariable Long id) {
        return motoristaService.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        motoristaService.deletar(id);
    }
}