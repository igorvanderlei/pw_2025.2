package br.edu.ufape.transporte.service;

import br.edu.ufape.transporte.model.Corrida;
import br.edu.ufape.transporte.model.Motorista;
import br.edu.ufape.transporte.repository.CorridaRepository;
import br.edu.ufape.transporte.repository.MotoristaRepository;
import jakarta.transaction.Transactional;

public class CorridaService {
	private CorridaRepository corridaRepo;
	private MotoristaRepository motoristaRepo;

	@Transactional
	public Corrida aceitarCorrida(Long corridaId, Long motoristaId) {
	  Corrida corrida = corridaRepo.findById(corridaId)
	      .orElseThrow(() -> new RecursoNaoEncontradoException("Corrida não encontrada"));

	  Motorista m = motoristaRepo.findById(motoristaId)
	      .orElseThrow(() -> new RecursoNaoEncontradoException("Motorista com id " + motoristaId + " não encontrado"));

	  if (!m.isDisponivel())
	      throw new EstadoInvalidoException("Motorista indisponível");
	  
	  m.setDisponivel(false);
	  motoristaRepo.save(m);

	  corrida.setMotorista(m);
	  return corridaRepo.save(corrida);
	}

}
