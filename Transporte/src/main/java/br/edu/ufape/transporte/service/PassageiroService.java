package br.edu.ufape.transporte.service;

import org.springframework.data.domain.Page;
import com.querydsl.core.types.Predicate;
import br.edu.ufape.transporte.model.Passageiro;
import org.springframework.data.domain.Pageable;

public interface PassageiroService {
	    Page<Passageiro> listar(Predicate filtro, Pageable pageable);
	    Passageiro registrar(Passageiro novo);
	    Passageiro atualizarCadastro(Long id, Passageiro dados);
	    void desativarConta(Long id);
	    Passageiro buscarPorId(Long id);
}
