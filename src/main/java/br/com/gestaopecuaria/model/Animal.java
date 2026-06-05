package br.com.gestaopecuaria.model;

import jakarta.persistence.*;
import java.time.LocalDate;

/**
 * Classe Animal - representa um animal do rebanho
 * Aplica ENCAPSULAMENTO: atributos privados com getters/setters
 */
@Entity
@Table(name = "animais")
public class Animal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nomeOuId;

    @Column(nullable = false)
    private String categoria; // Boi, Vaca, Bezerro, etc.

    @Column(nullable = false)
    private String sexo; // M ou F

    @Column(nullable = false)
    private String proprietario;

    private LocalDate dataNascimento;

    private String mae;

    private String fazenda;

    @Column(nullable = false)
    private String situacao; // Ativo, Vendido, Morto, Transferido

    @Column(length = 500)
    private String observacoes;

    // Construtor padrão (obrigatório pelo JPA)
    public Animal() {
        this.situacao = "Ativo";
    }

    // Construtor completo
    public Animal(String nomeOuId, String categoria, String sexo, String proprietario) {
        this.nomeOuId = nomeOuId;
        this.categoria = categoria;
        this.sexo = sexo;
        this.proprietario = proprietario;
        this.situacao = "Ativo";
    }

    // ── Getters e Setters (ENCAPSULAMENTO) ─────────────────────────────────

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNomeOuId() { return nomeOuId; }
    public void setNomeOuId(String nomeOuId) { this.nomeOuId = nomeOuId; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }

    public String getProprietario() { return proprietario; }
    public void setProprietario(String proprietario) { this.proprietario = proprietario; }

    public LocalDate getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(LocalDate dataNascimento) { this.dataNascimento = dataNascimento; }

    public String getMae() { return mae; }
    public void setMae(String mae) { this.mae = mae; }

    public String getFazenda() { return fazenda; }
    public void setFazenda(String fazenda) { this.fazenda = fazenda; }

    public String getSituacao() { return situacao; }
    public void setSituacao(String situacao) { this.situacao = situacao; }

    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }

    @Override
    public String toString() {
        return "Animal{id=" + id + ", nome='" + nomeOuId + "', categoria='" + categoria + "', situacao='" + situacao + "'}";
    }
}
