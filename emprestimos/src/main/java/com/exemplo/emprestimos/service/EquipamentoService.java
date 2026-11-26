package com.exemplo.emprestimos.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.exemplo.emprestimos.model.Equipamento;
import com.exemplo.emprestimos.model.TipoEquipamento;
import com.exemplo.emprestimos.repository.EmprestimoRepository;
import com.exemplo.emprestimos.repository.EquipamentoRepository;

@Service
public class EquipamentoService {

    private final EquipamentoRepository equipamentoRepository;
    private final EmprestimoRepository emprestimoRepository;

    public EquipamentoService(EquipamentoRepository equipamentoRepository,
                              EmprestimoRepository emprestimoRepository) {
        this.equipamentoRepository = equipamentoRepository;
        this.emprestimoRepository = emprestimoRepository;
    }

    public List<Equipamento> listar(TipoEquipamento tipo, Boolean disponivel) {
        if (tipo != null && disponivel != null) {
            return equipamentoRepository.findByTipoAndDisponivel(tipo, disponivel);
        }
        if (tipo != null) {
            return equipamentoRepository.findByTipo(tipo);
        }
        if (disponivel != null) {
            return equipamentoRepository.findByDisponivel(disponivel);
        }
        return equipamentoRepository.findAll();
    }

    public Equipamento buscar(Long id) {
        return equipamentoRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Equipamento não encontrado"));
    }

    public Equipamento cadastrar(Equipamento equipamento) {
        if (equipamentoRepository.existsByPatrimonio(equipamento.getPatrimonio())) {
            throw new IllegalStateException("Patrimônio já cadastrado");
        }
        equipamento.setId(null);
        equipamento.setDisponivel(true);
        return equipamentoRepository.save(equipamento);
    }

    public Equipamento atualizar(Long id, Equipamento dados) {
        Equipamento equipamento = buscar(id);
        if (dados.getNome() != null) {
            equipamento.setNome(dados.getNome());
        }
        if (dados.getTipo() != null) {
            equipamento.setTipo(dados.getTipo());
        }
        return equipamentoRepository.save(equipamento);
    }

    public void remover(Long id) {
        Equipamento equipamento = buscar(id);
        if (emprestimoRepository.existsByEquipamentoId(id)) {
            throw new IllegalStateException("Equipamento possui histórico de empréstimos");
        }
        equipamentoRepository.delete(equipamento);
    }
}
