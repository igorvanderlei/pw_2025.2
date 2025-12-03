package br.edu.ufape.transporte.model;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Data
public abstract class Pagamento {
	@Id
	@GeneratedValue
	private Long id;
	private BigDecimal valor;
	
	@OneToOne
	private Corrida corrida;
}
