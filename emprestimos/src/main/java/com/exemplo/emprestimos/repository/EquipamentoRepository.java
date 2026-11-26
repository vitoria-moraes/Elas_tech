package com.exemplo.emprestimos.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exemplo.emprestimos.model.Equipamento;
import com.exemplo.emprestimos.model.TipoEquipamento;

public interface
EquipamentoRepository extends JpaRepository<Equipamento, Long> {

    List<Equipamento> findByTipo(TipoEquipamento tipo);

    List<Equipamento> findByDisponivel(boolean disponivel);

    List<Equipamento> findByTipoAndDisponivel(TipoEquipamento tipo, boolean disponivel);

    boolean existsByPatrimonio(String patrimonio);
}
