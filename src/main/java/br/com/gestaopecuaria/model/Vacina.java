package br.com.gestaopecuaria.model;

import jakarta.persistence.*;
import java.time.LocalDate;

/**
 * Classe Vacina - controle sanitário do rebanho
 * ENCAPSULAMENTO: dados protegidos com getters/setters
 */
@Entity
@Table(name = "vacinas")
public class Vacina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nomeVacina;

    @Column(nullable = false)
    private String categoria; // categoria dos animais vacinados

    @Column(nullable = false)
    private LocalDate dataAplicacao;

    private LocalDate proximaDose;

    @Column(nullable = false)
    private Integer quantidadeAnimais;

    private String proprietario;
    private String responsavel;

    @Column(length = 500)
    private String observacoes;

    public Vacina() {}

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNomeVacina() { return nomeVacina; }
    public void setNomeVacina(String nomeVacina) { this.nomeVacina = nomeVacina; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public LocalDate getDataAplicacao() { return dataAplicacao; }
    public void setDataAplicacao(LocalDate dataAplicacao) { this.dataAplicacao = dataAplicacao; }

    public LocalDate getProximaDose() { return proximaDose; }
    public void setProximaDose(LocalDate proximaDose) { this.proximaDose = proximaDose; }

    public Integer getQuantidadeAnimais() { return quantidadeAnimais; }
    public void setQuantidadeAnimais(Integer quantidadeAnimais) { this.quantidadeAnimais = quantidadeAnimais; }

    public String getProprietario() { return proprietario; }
    public void setProprietario(String proprietario) { this.proprietario = proprietario; }

    public String getResponsavel() { return responsavel; }
    public void setResponsavel(String responsavel) { this.responsavel = responsavel; }

    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }
}
