package br.edu.ufape.transporte.model;

import jakarta.persistence.Entity;
import lombok.Data;

@Entity
@Data
public class PagamentoPix extends Pagamento {
	private String chavePix;
}
