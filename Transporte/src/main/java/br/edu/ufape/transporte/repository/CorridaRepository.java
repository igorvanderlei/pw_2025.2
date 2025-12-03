package br.edu.ufape.transporte.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import br.edu.ufape.transporte.model.Corrida;
import br.edu.ufape.transporte.model.Motorista;
import br.edu.ufape.transporte.model.Passageiro;
import br.edu.ufape.transporte.model.StatusCorrida;

@Repository
public interface CorridaRepository extends JpaRepository<Corrida, Long> {

    List<Corrida> findByMotorista(Motorista motorista);

    List<Corrida> findByPassageiro(Passageiro passageiro);

    List<Corrida> findByStatus(StatusCorrida status);

    @Query("SELECT c FROM Corrida c WHERE c.status = 'FINALIZADA' AND c.total >= :valorMinimo")
    List<Corrida> findCorridasFinalizadasComValorMaiorQue(double valorMinimo);

    @Query("SELECT c FROM Corrida c WHERE c.dataInicio BETWEEN :inicio AND :fim")
    List<Corrida> findCorridasPorPeriodo(java.time.LocalDateTime inicio, java.time.LocalDateTime fim);
}