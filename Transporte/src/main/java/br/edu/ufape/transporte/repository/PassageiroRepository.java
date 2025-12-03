package br.edu.ufape.transporte.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.querydsl.binding.QuerydslBinderCustomizer;
import org.springframework.data.querydsl.binding.QuerydslBindings;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import com.querydsl.core.types.dsl.StringPath;

import br.edu.ufape.transporte.model.Passageiro;
import br.edu.ufape.transporte.model.QPassageiro;


@Repository
public interface PassageiroRepository extends 
	JpaRepository<Passageiro, Long>, 
	QuerydslPredicateExecutor<Passageiro>,
	PagingAndSortingRepository<Passageiro, Long>,
	QuerydslBinderCustomizer<QPassageiro>

{

	Passageiro findByCpf(String cpf);
	
	boolean existsByCpfIgnoreCase(String cpf);
	
    List<Passageiro> findBySaldoGreaterThan(double valorMinimo);

    @Query("SELECT p FROM Passageiro p WHERE p.nome LIKE %:nome%")
    List<Passageiro> buscarPorNomeParcial(String nome);
    

    @Override
    default void customize(QuerydslBindings bindings, QPassageiro root) {
        // Filtro genérico para todos os campos String: contém, ignore case
        bindings.bind(String.class)
                .first((StringPath path, String value) -> path.containsIgnoreCase(value));

        // Filtro numérico: saldo mínimo
        bindings.bind(root.saldo).first((path, valor) -> path.goe(valor));
    }
}