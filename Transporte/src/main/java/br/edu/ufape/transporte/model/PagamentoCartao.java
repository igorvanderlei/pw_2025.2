package br.edu.ufape.transporte.model;

import jakarta.persistence.Entity;
import lombok.Data;

@Entity
@Data
public class PagamentoCartao extends Pagamento {
	private String numeroCartao;
}
