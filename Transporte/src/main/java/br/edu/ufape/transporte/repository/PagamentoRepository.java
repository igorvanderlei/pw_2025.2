package br.edu.ufape.transporte.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.ufape.transporte.model.Pagamento;

public interface PagamentoRepository 
		extends JpaRepository<Pagamento, Long> {

}
