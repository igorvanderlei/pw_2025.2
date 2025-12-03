package br.edu.ufape.transporte.service;

public class EstadoInvalidoException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public EstadoInvalidoException(String msg) {
		super(msg);
	}
}
