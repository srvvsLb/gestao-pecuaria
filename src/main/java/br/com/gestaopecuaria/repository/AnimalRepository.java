package br.com.gestaopecuaria.repository;

import br.com.gestaopecuaria.model.Animal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository de Animal - acesso ao banco de dados
 */
@Repository
public interface AnimalRepository extends JpaRepository<Animal, Long> {

    List<Animal> findByProprietario(String proprietario);

    List<Animal> findByCategoria(String categoria);

    List<Animal> findBySituacao(String situacao);

    List<Animal> findBySituacaoAndCategoria(String situacao, String categoria);

    @Query("SELECT DISTINCT a.proprietario FROM Animal a ORDER BY a.proprietario")
    List<String> findAllProprietarios();

    long countBySituacao(String situacao);

    long countByCategoria(String categoria);
}
