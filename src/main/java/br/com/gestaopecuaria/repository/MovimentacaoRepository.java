package br.com.gestaopecuaria.repository;

import br.com.gestaopecuaria.model.Movimentacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * Repository de Movimentacao - acesso ao banco de dados de movimentações
 */
@Repository
public interface MovimentacaoRepository extends JpaRepository<Movimentacao, Long> {

    List<Movimentacao> findByProprietario(String proprietario);

    List<Movimentacao> findByCategoria(String categoria);

    @Query("SELECT m FROM Movimentacao m WHERE TYPE(m) = :tipo")
    List<Movimentacao> findByTipoClasse(@Param("tipo") Class<?> tipo);

    @Query("SELECT m FROM Movimentacao m WHERE m.data BETWEEN :inicio AND :fim ORDER BY m.data DESC")
    List<Movimentacao> findByPeriodo(@Param("inicio") LocalDate inicio, @Param("fim") LocalDate fim);

    @Query("SELECT m FROM Movimentacao m ORDER BY m.data DESC")
    List<Movimentacao> findAllOrderByDataDesc();

    @Query("SELECT DISTINCT m.proprietario FROM Movimentacao m ORDER BY m.proprietario")
    List<String> findAllProprietarios();
}
