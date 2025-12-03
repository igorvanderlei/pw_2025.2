package br.edu.ufape.transporte.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import lombok.Data;

@Entity
@Data
public class Passageiro extends Pessoa implements Avaliavel{
	private BigDecimal saldo;
	private List<Integer> avaliacoes;
	private boolean ativo;
	
	
	public void receberAvaliacao(Integer avaliacao) {
		if(avaliacoes == null)
			avaliacoes = new ArrayList<Integer>();
		avaliacoes.add(avaliacao);
	}


	public float getMediaAvaliacao() {
		if(avaliacoes == null)
			return 3.0f;
		
	    return (float) avaliacoes.stream()
	            .mapToInt(Integer::intValue)
	            .average()
	            .orElse(3.0f);
	}
}
