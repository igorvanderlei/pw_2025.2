package br.edu.ufape.transporte.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import br.edu.ufape.transporte.model.Passageiro;
import br.edu.ufape.transporte.repository.PassageiroRepository;

@ExtendWith(MockitoExtension.class)
class PassageiroServiceMockTest {
	@InjectMocks
    private PassageiroServiceImpl passageiroService;
	
	@Mock
    private PassageiroRepository passageiroRepository;

    private Passageiro novo;
    
    @BeforeEach
    void setup() {
        novo = new Passageiro();
        novo.setNome("Igor Vanderlei");
        novo.setCpf("12345678900");
        novo.setAtivo(true);
    }
    
    @Test
    void deveLancarExcecao_QuandoCpfJaExistir() {
        // cenário
        when(passageiroRepository.existsByCpfIgnoreCase("12345678900")).thenReturn(true);

        // ação + verificação
        RegistroDuplicadoException ex = assertThrows(
        		RegistroDuplicadoException.class,
            () -> passageiroService.registrar(novo)
        );

        assertEquals("Já existe passageiro com este CPF.", ex.getMessage());
        verify(passageiroRepository, never()).save(any());
    }
    
    @Test
    void deveRegistrar_QuandoCpfNaoExistir() {
        // cenário
        when(passageiroRepository.existsByCpfIgnoreCase("12345678900")).thenReturn(false);
        when(passageiroRepository.save(any(Passageiro.class))).thenAnswer(inv -> inv.getArgument(0));

        // ação
        Passageiro salvo = passageiroService.registrar(novo);

        // verificação
        assertNotNull(salvo);
        assertTrue(salvo.isAtivo());
        verify(passageiroRepository).save(any(Passageiro.class));
    }

}
