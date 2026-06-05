package br.com.gestaopecuaria.repository;

import br.com.gestaopecuaria.model.Vacina;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface VacinaRepository extends JpaRepository<Vacina, Long> {

    List<Vacina> findByProprietario(String proprietario);

    List<Vacina> findByProximaDoseBefore(LocalDate data);

    List<Vacina> findAllByOrderByDataAplicacaoDesc();
}
