package com.autogest.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.autogest.model.Motorista;
import com.autogest.repository.MotoristaRepository;

@Service
public class MotoristaService {

    @Autowired
    private MotoristaRepository motoristaRepository;

    public Motorista salvar(Motorista m) {
        return motoristaRepository.save(m);
    }

    public List<Motorista> listar() {
        return motoristaRepository.findAll();
    }

    public Motorista buscarPorId(Long id) {
        return motoristaRepository.findById(id).orElse(null);
    }

    public void deletar(Long id) {
        motoristaRepository.deleteById(id);
    }
}