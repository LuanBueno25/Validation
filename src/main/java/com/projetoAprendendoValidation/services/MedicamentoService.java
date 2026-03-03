package com.projetoAprendendoValidation.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projetoAprendendoValidation.entities.Medicamento;
import com.projetoAprendendoValidation.repository.MedicamentoRepository;

@Service
public class MedicamentoService {

	private final MedicamentoRepository medicamentoRepository;

	public MedicamentoService(MedicamentoRepository medicamentoRepository) {
	    this.medicamentoRepository = medicamentoRepository;
	}

	public List<Medicamento> buscarTodosMedicamento() {
	    return medicamentoRepository.findAll();
	}

	public Medicamento buscarMedicamentoPorId(Long id) {
	    Optional<Medicamento> medicamento = medicamentoRepository.findById(id);
	    return medicamento.orElse(null);
	}

	public Medicamento salvarMedicamento(Medicamento medicamento) {
	    return medicamentoRepository.save(medicamento);
	}

	public Medicamento atualizarMedicamento(Long id, Medicamento medicamento) {
	    Optional<Medicamento> medicamentoExistente = medicamentoRepository.findById(id);
	    if (medicamentoExistente.isPresent()) {
	        medicamento.setId(id);
	        return medicamentoRepository.save(medicamento);
	    }
	    return null;
	}

	public boolean apagarMedicamento(Long id) {
	    if (medicamentoRepository.existsById(id)) {
	        medicamentoRepository.deleteById(id);
	        return true;
	    }
	    return false;
	}
	
}
