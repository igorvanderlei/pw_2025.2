package br.edu.ufape.transporte.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.querydsl.core.types.Predicate;

import br.edu.ufape.transporte.model.Passageiro;
import br.edu.ufape.transporte.repository.PassageiroRepository;


@Service
@Transactional
public class PassageiroServiceImpl implements PassageiroService {

	@Autowired
    private PassageiroRepository passageiroRepo;
	
    @Override
    @Transactional(readOnly = true)
    public Page<Passageiro> listar(Predicate filtro, Pageable pageable) {
        return passageiroRepo.findAll(filtro, pageable);
    }

    @Override
    public Passageiro registrar(Passageiro novo) {
//        if (passageiroRepo.existsByCpfIgnoreCase(novo.getCpf())) {
//            throw new RegistroDuplicadoException("Já existe passageiro com este CPF.");
//        }
        novo.setAtivo(true);
        return passageiroRepo.save(novo);
    }

    @Override
    public Passageiro atualizarCadastro(Long id, Passageiro dados) {
        Passageiro existente = passageiroRepo.findById(id)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Passageiro não encontrado"));
        existente.setNome(dados.getNome());
        existente.setTelefone(dados.getTelefone());
        return passageiroRepo.save(existente);
    }

    @Override
    public void desativarConta(Long id) {
        Passageiro p = passageiroRepo.findById(id)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Passageiro não encontrado"));
        p.setAtivo(false);
        passageiroRepo.save(p);
    }

    @Override
    @Transactional(readOnly = true)
    public Passageiro buscarPorId(Long id) {
        return passageiroRepo.findById(id)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Passageiro não encontrado"));
    }
}
