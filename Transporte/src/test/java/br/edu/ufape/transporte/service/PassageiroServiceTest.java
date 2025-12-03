package br.edu.ufape.transporte.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.ActiveProfiles;

import br.edu.ufape.transporte.model.Passageiro;
import br.edu.ufape.transporte.repository.PassageiroRepository;
import jakarta.transaction.Transactional;

@SpringBootTest
@ActiveProfiles("test") 
@Transactional 
class PassageiroServiceTest {
	@Autowired
    private PassageiroService passageiroService;

    @Autowired
    private PassageiroRepository passageiroRepository;

    @Test
    @Rollback
    void naoDevePermitirRegistrarDoisPassageirosComMesmoCpf() {
        // arrange
        String cpfDuplicado = "12345678900";

        Passageiro p1 = new Passageiro();
        p1.setNome("Primeiro Passageiro");
        p1.setCpf(cpfDuplicado);

        Passageiro p2 = new Passageiro();
        p2.setNome("Segundo Passageiro");
        p2.setCpf(cpfDuplicado); // <- mesmo CPF

        // act
        passageiroService.registrar(p1);

        // assert
        RegistroDuplicadoException ex = assertThrows(
        		RegistroDuplicadoException.class,
            () -> passageiroService.registrar(p2),
            "Deveria lançar exceção para CPF duplicado"
        );
        assertEquals("Já existe passageiro com este CPF.", ex.getMessage());

        // sanity check: continua havendo apenas 1 passageiro com esse CPF
        long qtd = passageiroRepository.count();
        assertEquals(1L, qtd, "Não deve inserir o segundo registro");
    }

}
