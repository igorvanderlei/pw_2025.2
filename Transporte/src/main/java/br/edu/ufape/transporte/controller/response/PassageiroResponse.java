package br.edu.ufape.transporte.controller.response;

import java.math.BigDecimal;

import org.modelmapper.ModelMapper;

import br.edu.ufape.transporte.model.Passageiro;
import lombok.Data;

@Data
public class PassageiroResponse {
	private Long id;
	private String nome;
	private String cpf;
	private String telefone;
	private BigDecimal saldo;
	private boolean ativo;
	
	public PassageiroResponse(Passageiro p) {
		ModelMapper modelMapper = new ModelMapper();
	    modelMapper.getConfiguration()
        .setSkipNullEnabled(true);
		modelMapper.map(p, this);	
	}
	
}
