package br.edu.ufape.transporte.model;

import java.math.BigDecimal;
import java.util.Date;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Version;
import lombok.Data;

@Data
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Corrida {
	@Id
	@GeneratedValue
	private Long id;
	@Version
	private Long version;
	private String origem;
	private String destino;
	private double distanciaKm;
	private BigDecimal total;
	private Date dataInicio;
	
    @Enumerated(EnumType.STRING)
	private StatusCorrida status;
	
	@ManyToOne
	private Passageiro passageiro;
	
	@ManyToOne
	private Motorista motorista;
	
	@OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
	private Rota rota;
	
	public abstract void calcularTotal();
	
}
