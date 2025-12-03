package br.edu.ufape.transporte;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.util.Date;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.querydsl.core.types.Predicate;

import br.edu.ufape.transporte.model.Corrida;
import br.edu.ufape.transporte.model.CorridaEconomica;
import br.edu.ufape.transporte.model.Motorista;
import br.edu.ufape.transporte.model.Passageiro;
import br.edu.ufape.transporte.model.QPassageiro;
import br.edu.ufape.transporte.model.StatusCorrida;
import br.edu.ufape.transporte.model.Veiculo;
import br.edu.ufape.transporte.repository.CorridaRepository;
import br.edu.ufape.transporte.repository.MotoristaRepository;
import br.edu.ufape.transporte.repository.PassageiroRepository;
import br.edu.ufape.transporte.repository.VeiculoRepository;
import jakarta.transaction.Transactional;

@SpringBootTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class TransporteApplicationTests {

	@Autowired 
	private VeiculoRepository veiculoRepository;
	@Autowired 
	private MotoristaRepository motoristaRepository;
	@Autowired 
	private PassageiroRepository passageiroRepository;
	@Autowired 
	private CorridaRepository corridaRepository;

	@BeforeAll
	void seedDatabase() {
		// se já houver motoristas, assume base populada
		if (motoristaRepository.count() > 0L || passageiroRepository.count() > 0L) {
			return;
		}

		// ===== Veículos (não salva antes para setar no OneToOne do Motorista - relação com cascade) =====
		Veiculo v1 = new Veiculo( null, "ABC-1234", "Fiat Cronos", 4);
		Veiculo v2 = new Veiculo(null, "DEF-5678", "Toyota Corolla", 4);
		Veiculo v3 = new Veiculo(null, "GHI-9012", "Renault Kwid", 4);

		// ===== Motoristas (subclasse de Pessoa; JPA gravará em pessoa + motorista) =====
		Motorista m1 = new Motorista();
		m1.setNome("Carlos Silva");
		m1.setCpf("11111111111");
		m1.setTelefone("81988887777");
		m1.setCnh("CNH12345");
		m1.setAvaliacaoMedia(4.8);
		m1.setDisponivel(true);
		m1.setVeiculo(v1); 
		m1 = motoristaRepository.save(m1);

		Motorista m2 = new Motorista();
		m2.setNome("Mariana Costa");
		m2.setCpf("22222222222");
		m2.setTelefone("81977776666");
		m2.setCnh("CNH67890");
		m2.setAvaliacaoMedia(4.5);
		m2.setDisponivel(true);
		m1.setVeiculo(v2); 
		m2 = motoristaRepository.save(m2);

		Motorista m3 = new Motorista();
		m3.setNome("Rafael Santos");
		m3.setCpf("33333333333");
		m3.setTelefone("81999998888");
		m3.setCnh("CNH11122");
		m3.setAvaliacaoMedia(4.1);
		m3.setDisponivel(false);
		m1.setVeiculo(v3); 
		m3 = motoristaRepository.save(m3);

		// ===== Passageiros (subclasse de Pessoa) =====
		Passageiro p4 = new Passageiro();
		p4.setNome("Igor Medeiros");
		p4.setCpf("44444444444");
		p4.setTelefone("81966665555");
		p4.setSaldo(new BigDecimal(150.00));
		p4 = passageiroRepository.save(p4);

		Passageiro p5 = new Passageiro();
		p5.setNome("Ana Beatriz");
		p5.setCpf("55555555555");
		p5.setTelefone("81955554444");
		p5.setSaldo(new BigDecimal(75.50));
		p5 = passageiroRepository.save(p5);

		Passageiro p6 = new Passageiro();
		p6.setNome("Luís Fernando");
		p6.setCpf("66666666666");
		p6.setTelefone("81944443333");
		p6.setSaldo(new BigDecimal(200.00));
		p6 = passageiroRepository.save(p6);

		// ===== Corridas =====

		Corrida c1 = new CorridaEconomica();
		c1.setMotorista(m1);
		c1.setPassageiro(p4);
		c1.setDataInicio(new Date());
		c1.setTotal(new BigDecimal(22.50));
		c1.setStatus(StatusCorrida.FINALIZADA);
		corridaRepository.save(c1);

	}
	
	@Test
	void deveFiltrarPorNomeComQueryDsl() {
		QPassageiro q = QPassageiro.passageiro;

		Predicate filtro = q.nome.containsIgnoreCase("ana");
		Iterable<Passageiro> resultado = passageiroRepository.findAll(filtro);

		assertThat(resultado)
		.extracting(Passageiro::getNome)
		.containsExactly("Ana Beatriz");
	}

	@Test
	void deveFiltrarPorSaldoMinimoComQueryDsl() {
		QPassageiro q = QPassageiro.passageiro;

		Predicate filtro = q.saldo.goe(new BigDecimal("100.00"));
		Iterable<Passageiro> resultado = passageiroRepository.findAll(filtro);

		assertThat(resultado)
		.extracting(Passageiro::getNome)
		.containsExactlyInAnyOrder("Igor Medeiros", "Luís Fernando");
	}


	@Test
	void contextLoads() {
	}

}
