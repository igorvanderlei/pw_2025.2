package br.edu.ufape.transporte.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import br.edu.ufape.transporte.model.Motorista;

@Repository
public interface MotoristaRepository extends JpaRepository<Motorista, Long> {

    List<Motorista> findByDisponivelTrue();

    @Query("SELECT m FROM Motorista m WHERE m.avaliacaoMedia >= :notaMinima")
    List<Motorista> findMotoristasComAvaliacaoSuperiorA(double notaMinima);

    @Query("SELECT m FROM Motorista m WHERE m.veiculo.capacidade >= :capacidadeMinima")
    List<Motorista> findPorCapacidadeVeiculo(int capacidadeMinima);
}