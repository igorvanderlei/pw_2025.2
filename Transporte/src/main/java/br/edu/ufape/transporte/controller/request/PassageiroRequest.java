package br.edu.ufape.transporte.controller.request;

import java.math.BigDecimal;

import br.edu.ufape.transporte.model.Passageiro;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PassageiroRequest {
	@NotBlank(message = "preencha o nome")
	private String nome;
	@NotBlank
	private String cpf;
	private String telefone;
	
	public Passageiro toModel() {
		Passageiro p = new Passageiro();
		p.setAtivo(true);
		p.setNome(this.nome);
		p.setCpf(this.cpf);
		p.setTelefone(this.telefone);
		p.setSaldo(BigDecimal.ZERO);
		return p;
	}

}
