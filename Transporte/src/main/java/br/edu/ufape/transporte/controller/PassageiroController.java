package br.edu.ufape.transporte.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.querydsl.binding.QuerydslPredicate;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.SortDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort.Direction;

import com.querydsl.core.types.Predicate;

import br.edu.ufape.transporte.controller.request.PassageiroRequest;
import br.edu.ufape.transporte.controller.response.PassageiroResponse;
import br.edu.ufape.transporte.model.Passageiro;
import br.edu.ufape.transporte.repository.PassageiroRepository;
import br.edu.ufape.transporte.service.PassageiroService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/passageiros")
public class PassageiroController {
	@Autowired
	private PassageiroService passageiroService;

	@PostMapping
	@ResponseStatus(code = HttpStatus.CREATED)
	public PassageiroResponse criarPassageiro(@RequestBody 
											  @Valid PassageiroRequest novo) {
		Passageiro p = novo.toModel();
		p = passageiroService.registrar(p);
		return new PassageiroResponse(p);
	}
	
	@GetMapping("/{id}")
	public PassageiroResponse localizarPorId(@PathVariable("id") Long id) {
		Passageiro p = passageiroService.buscarPorId(id);
		return new PassageiroResponse(p);
	}
	

}
