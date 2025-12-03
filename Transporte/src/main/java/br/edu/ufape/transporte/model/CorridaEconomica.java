package br.edu.ufape.transporte.model;

import java.math.BigDecimal;

import jakarta.persistence.Entity;

@Entity
public class CorridaEconomica extends Corrida {
	public void calcularTotal() {
		setTotal(new BigDecimal(getDistanciaKm()* 1.5f) );
	}
}
