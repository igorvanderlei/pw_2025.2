package br.edu.ufape.transporte.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Entity
@Data
public class Motorista extends Pessoa {
	@Id
	@GeneratedValue
	private Long id;
	private String cnh;
	private double avaliacaoMedia;
	private List<Integer> avaliacoes;
	private boolean disponivel;
	
	@OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
	private Veiculo veiculo;
	
}
