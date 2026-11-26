package com.exemplo.emprestimos.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.exemplo.emprestimos.model.Colaborador;
import com.exemplo.emprestimos.repository.ColaboradorRepository;

@Service
public class ColaboradorService {

    private final ColaboradorRepository colaboradorRepository;

    public ColaboradorService(ColaboradorRepository colaboradorRepository) {
        this.colaboradorRepository = colaboradorRepository;
    }

    public List<Colaborador> listar() {
        return colaboradorRepository.findAll();
    }

    public Colaborador buscar(Long id) {
        return colaboradorRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Colaborador não encontrado"));
    }

    public Colaborador cadastrar(Colaborador colaborador) {
        if (colaboradorRepository.existsByEmail(colaborador.getEmail())) {
            throw new IllegalStateException("E-mail já cadastrado");
        }
        colaborador.setId(null);
        return colaboradorRepository.save(colaborador);
    }
}
