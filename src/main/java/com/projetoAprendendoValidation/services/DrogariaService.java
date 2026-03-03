package com.projetoAprendendoValidation.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projetoAprendendoValidation.entities.Drogaria;
import com.projetoAprendendoValidation.repository.DrogariaRepository;

@Service
public class DrogariaService {

	private final DrogariaRepository drogariaRepository;

	public DrogariaService(DrogariaRepository drogariaRepository) {
	    this.drogariaRepository = drogariaRepository;
	}

	public List<Drogaria> buscarTodosDrogaria() {
	    return drogariaRepository.findAll();
	}

	public Drogaria buscarDrogariaPorId(Long id) {
	    Optional<Drogaria> drogaria = drogariaRepository.findById(id);
	    return drogaria.orElse(null);
	}

	public Drogaria salvarDrogaria(Drogaria drogaria) {
	    return drogariaRepository.save(drogaria);
	}

	public Drogaria atualizarDrogaria(Long id, Drogaria drogaria) {
	    Optional<Drogaria> drogariaExistente = drogariaRepository.findById(id);
	    if (drogariaExistente.isPresent()) {
	        drogaria.setId(id);
	        return drogariaRepository.save(drogaria);
	    }
	    return null;
	}

	public boolean apagarDrogaria(Long id) {
	    if (drogariaRepository.existsById(id)) {
	        drogariaRepository.deleteById(id);
	        return true;
	    }
	    return false;
	}
	
}
