package br.edu.ufape.transporte.model;

import java.math.BigDecimal;

import jakarta.persistence.Entity;

@Entity
public class CorridaPremium extends Corrida {

	@Override
	public void calcularTotal() {
		setTotal(new BigDecimal(getDistanciaKm()* 2) );
	}

}
